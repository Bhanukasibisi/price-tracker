import React, { useState, useEffect } from 'react';
import { useSearchParams } from 'react-router-dom';
import { useQuery } from 'react-query';
import { productService, ProductSearchDto } from '../services/productService';
import { useAuth } from '../hooks/useAuth';
import toast from 'react-hot-toast';
import { Search as SearchIcon, Heart, ExternalLink, Star, ShoppingCart } from 'lucide-react';

const Search: React.FC = () => {
  const [searchParams, setSearchParams] = useSearchParams();
  const [query, setQuery] = useState(searchParams.get('q') || '');
  const { user } = useAuth();

  const { data: products, isLoading, error } = useQuery(
    ['search', query],
    () => productService.searchProducts(query),
    {
      enabled: query.length > 0,
      staleTime: 5 * 60 * 1000, // 5 minutes
    }
  );

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    if (query.trim()) {
      setSearchParams({ q: query.trim() });
    }
  };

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
        return <span className="bg-red-500 text-white px-2 py-1 rounded text-xs font-bold">🔥 LOOT DEAL</span>;
      case 'GOOD_DEAL':
        return <span className="bg-orange-500 text-white px-2 py-1 rounded text-xs font-bold">⚡ GOOD DEAL</span>;
      case 'REGULAR_DEAL':
        return <span className="bg-green-500 text-white px-2 py-1 rounded text-xs font-bold">💰 DEAL</span>;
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

  if (error) {
    return (
      <div className="text-center py-12">
        <p className="text-red-600">Error searching products. Please try again.</p>
      </div>
    );
  }

  return (
    <div className="max-w-7xl mx-auto">
      {/* Search Header */}
      <div className="mb-8">
        <form onSubmit={handleSearch} className="flex gap-4">
          <div className="flex-1 relative">
            <SearchIcon className="absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400 h-5 w-5" />
            <input
              type="text"
              value={query}
              onChange={(e) => setQuery(e.target.value)}
              placeholder="Search for products..."
              className="w-full pl-10 pr-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent text-lg"
            />
          </div>
          <button
            type="submit"
            className="bg-blue-600 text-white px-6 py-3 rounded-lg hover:bg-blue-700 font-medium"
          >
            Search
          </button>
        </form>
      </div>

      {/* Results */}
      {isLoading ? (
        <div className="flex justify-center py-12">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
        </div>
      ) : products && products.length > 0 ? (
        <>
          <div className="mb-6">
            <h2 className="text-2xl font-bold text-gray-800">
              Search Results for "{query}" ({products.length} products)
            </h2>
          </div>
          
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {products.map((product) => (
              <div key={`${product.platform}-${product.id}`} className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-lg transition-shadow">
                <div className="relative">
                  <img
                    src={product.imageUrl || '/placeholder-product.jpg'}
                    alt={product.name}
                    className="w-full h-48 object-cover"
                    onError={(e) => {
                      (e.target as HTMLImageElement).src = '/placeholder-product.jpg';
                    }}
                  />
                  <div className="absolute top-2 left-2">
                    {getDealBadge(product.dealType)}
                  </div>
                  <div className="absolute top-2 right-2">
                    <span className={`px-2 py-1 rounded text-xs font-medium ${getPlatformColor(product.platform)}`}>
                      {product.platform}
                    </span>
                  </div>
                </div>
                
                <div className="p-4">
                  <h3 className="font-semibold text-gray-800 mb-2 line-clamp-2">
                    {product.name}
                  </h3>
                  
                  {product.brand && (
                    <p className="text-sm text-gray-600 mb-2">{product.brand}</p>
                  )}
                  
                  <div className="flex items-center mb-2">
                    {product.rating > 0 && (
                      <>
                        <Star className="h-4 w-4 text-yellow-400 fill-current" />
                        <span className="text-sm text-gray-600 ml-1">
                          {product.rating.toFixed(1)} ({product.reviewCount || 0} reviews)
                        </span>
                      </>
                    )}
                  </div>
                  
                  <div className="flex items-center justify-between mb-4">
                    <div>
                      <span className="text-2xl font-bold text-green-600">
                        ₹{product.currentPrice.toLocaleString()}
                      </span>
                      {product.originalPrice > product.currentPrice && (
                        <span className="text-sm text-gray-500 line-through ml-2">
                          ₹{product.originalPrice.toLocaleString()}
                        </span>
                      )}
                    </div>
                    {product.discountPercentage > 0 && (
                      <span className="text-sm font-medium text-red-600">
                        {product.discountPercentage}% OFF
                      </span>
                    )}
                  </div>
                  
                  <div className="flex gap-2">
                    <a
                      href={product.affiliateUrl}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="flex-1 bg-blue-600 text-white py-2 px-4 rounded-lg hover:bg-blue-700 text-center font-medium flex items-center justify-center gap-2"
                    >
                      <ShoppingCart className="h-4 w-4" />
                      Buy Now
                    </a>
                    <button
                      onClick={() => handleAddToWatchlist(product)}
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
      ) : query ? (
        <div className="text-center py-12">
          <p className="text-gray-600">No products found for "{query}". Try different keywords.</p>
        </div>
      ) : (
        <div className="text-center py-12">
          <SearchIcon className="h-16 w-16 text-gray-400 mx-auto mb-4" />
          <p className="text-gray-600">Enter a search term to find products</p>
        </div>
      )}
    </div>
  );
};

export default Search;
