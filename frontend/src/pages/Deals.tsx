import React, { useState } from 'react';
import { useQuery } from 'react-query';
import { productService, ProductSearchDto } from '../services/productService';
import { useAuth } from '../hooks/useAuth';
import toast from 'react-hot-toast';
import { Star, ShoppingCart, Heart, Filter } from 'lucide-react';

const Deals: React.FC = () => {
  const [minDiscount, setMinDiscount] = useState(30);
  const [selectedPlatform, setSelectedPlatform] = useState('ALL');
  const { user } = useAuth();

  const { data: deals, isLoading, error } = useQuery(
    ['deals', minDiscount],
    () => productService.getDeals(minDiscount),
    {
      staleTime: 5 * 60 * 1000, // 5 minutes
    }
  );

  const handleAddToWatchlist = async (product: ProductSearchDto) => {
    if (!user) {
      toast.error('Please login to add products to watchlist');
      return;
    }

    try {
      await productService.addToWatchlist(parseInt(product.id));
      toast.success('Added to watchlist!');
    } catch (error: any) {
      toast.error(error.response?.data?.message || 'Failed to add to watchlist');
    }
  };

  const getDealBadge = (dealType: string) => {
    switch (dealType) {
      case 'LOOT_DEAL':
        return <span className="bg-red-500 text-white px-3 py-1 rounded-full text-sm font-bold">🔥 LOOT DEAL</span>;
      case 'GOOD_DEAL':
        return <span className="bg-orange-500 text-white px-3 py-1 rounded-full text-sm font-bold">⚡ GOOD DEAL</span>;
      case 'REGULAR_DEAL':
        return <span className="bg-green-500 text-white px-3 py-1 rounded-full text-sm font-bold">💰 DEAL</span>;
      default:
        return null;
    }
  };

  const getPlatformColor = (platform: string) => {
    switch (platform) {
      case 'AMAZON':
        return 'bg-orange-100 text-orange-800';
      case 'FLIPKART':
        return 'bg-blue-100 text-blue-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  };

  const filteredDeals = deals?.filter(deal => 
    selectedPlatform === 'ALL' || deal.platform === selectedPlatform
  ) || [];

  if (error) {
    return (
      <div className="text-center py-12">
        <p className="text-red-600">Error loading deals. Please try again.</p>
      </div>
    );
  }

  return (
    <div className="max-w-7xl mx-auto">
      {/* Header */}
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-4">🔥 Hot Deals</h1>
        <p className="text-gray-600">Discover amazing deals and price drops across all platforms</p>
      </div>

      {/* Filters */}
      <div className="bg-white rounded-lg shadow-md p-6 mb-8">
        <div className="flex flex-wrap gap-4 items-center">
          <div className="flex items-center gap-2">
            <Filter className="h-5 w-5 text-gray-600" />
            <span className="font-medium text-gray-700">Filters:</span>
          </div>
          
          <div className="flex items-center gap-2">
            <label className="text-sm text-gray-600">Min Discount:</label>
            <select
              value={minDiscount}
              onChange={(e) => setMinDiscount(Number(e.target.value))}
              className="border border-gray-300 rounded px-3 py-1 text-sm"
            >
              <option value={10}>10%+</option>
              <option value={20}>20%+</option>
              <option value={30}>30%+</option>
              <option value={50}>50%+</option>
            </select>
          </div>
          
          <div className="flex items-center gap-2">
            <label className="text-sm text-gray-600">Platform:</label>
            <select
              value={selectedPlatform}
              onChange={(e) => setSelectedPlatform(e.target.value)}
              className="border border-gray-300 rounded px-3 py-1 text-sm"
            >
              <option value="ALL">All Platforms</option>
              <option value="AMAZON">Amazon</option>
              <option value="FLIPKART">Flipkart</option>
            </select>
          </div>
        </div>
      </div>

      {/* Results */}
      {isLoading ? (
        <div className="flex justify-center py-12">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
        </div>
      ) : filteredDeals.length > 0 ? (
        <>
          <div className="mb-6">
            <h2 className="text-xl font-semibold text-gray-800">
              {filteredDeals.length} deals found ({minDiscount}%+ discount)
            </h2>
          </div>
          
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
            {filteredDeals.map((deal) => (
              <div key={`${deal.platform}-${deal.id}`} className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-lg transition-shadow">
                <div className="relative">
                  <img
                    src={deal.imageUrl || '/placeholder-product.jpg'}
                    alt={deal.name}
                    className="w-full h-48 object-cover"
                    onError={(e) => {
                      (e.target as HTMLImageElement).src = '/placeholder-product.jpg';
                    }}
                  />
                  <div className="absolute top-2 left-2">
                    {getDealBadge(deal.dealType)}
                  </div>
                  <div className="absolute top-2 right-2">
                    <span className={`px-2 py-1 rounded text-xs font-medium ${getPlatformColor(deal.platform)}`}>
                      {deal.platform}
                    </span>
                  </div>
                  <div className="absolute bottom-2 right-2">
                    <span className="bg-red-500 text-white px-2 py-1 rounded text-sm font-bold">
                      {deal.discountPercentage}% OFF
                    </span>
                  </div>
                </div>
                
                <div className="p-4">
                  <h3 className="font-semibold text-gray-800 mb-2 line-clamp-2">
                    {deal.name}
                  </h3>
                  
                  {deal.brand && (
                    <p className="text-sm text-gray-600 mb-2">{deal.brand}</p>
                  )}
                  
                  <div className="flex items-center mb-2">
                    {deal.rating > 0 && (
                      <>
                        <Star className="h-4 w-4 text-yellow-400 fill-current" />
                        <span className="text-sm text-gray-600 ml-1">
                          {deal.rating.toFixed(1)} ({deal.reviewCount || 0})
                        </span>
                      </>
                    )}
                  </div>
                  
                  <div className="flex items-center justify-between mb-4">
                    <div>
                      <span className="text-xl font-bold text-green-600">
                        ₹{deal.currentPrice.toLocaleString()}
                      </span>
                      {deal.originalPrice > deal.currentPrice && (
                        <span className="text-sm text-gray-500 line-through ml-2">
                          ₹{deal.originalPrice.toLocaleString()}
                        </span>
                      )}
                    </div>
                  </div>
                  
                  <div className="flex gap-2">
                    <a
                      href={deal.affiliateUrl}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="flex-1 bg-blue-600 text-white py-2 px-4 rounded-lg hover:bg-blue-700 text-center font-medium flex items-center justify-center gap-2"
                    >
                      <ShoppingCart className="h-4 w-4" />
                      Buy Now
                    </a>
                    <button
                      onClick={() => handleAddToWatchlist(deal)}
                      className="bg-gray-100 text-gray-600 py-2 px-4 rounded-lg hover:bg-gray-200 flex items-center justify-center"
                    >
                      <Heart className="h-4 w-4" />
                    </button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </>
      ) : (
        <div className="text-center py-12">
          <p className="text-gray-600">No deals found with {minDiscount}%+ discount. Try lowering the discount threshold.</p>
        </div>
      )}
    </div>
  );
};

export default Deals;
