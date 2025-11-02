import React from 'react';
import { useQuery, useMutation, useQueryClient } from 'react-query';
import { productService } from '../services/productService';
import toast from 'react-hot-toast';
import { Heart, ExternalLink, Star, ShoppingCart, Trash2, TrendingUp, TrendingDown } from 'lucide-react';

interface WatchlistItem {
  id: number;
  product: {
    id: number;
    name: string;
    platform: string;
    platformProductId: string;
    imageUrl: string;
    productUrl: string;
    affiliateUrl: string;
    category: string;
    brand: string;
    currentPrice: number;
    originalPrice: number;
    discountPercentage: number;
    isAvailable: boolean;
    rating: number;
    reviewCount: number;
  };
  addedAt: string;
  alertThreshold: number;
  priceWhenAdded: number;
  isActive: boolean;
}

const Watchlist: React.FC = () => {
  const queryClient = useQueryClient();

  const { data: watchlist, isLoading, error } = useQuery(
    'watchlist',
    async () => {
      const response = await fetch('/api/watchlist', {
        headers: {
          'Authorization': `Bearer ${localStorage.getItem('token')}`
        }
      });
      if (!response.ok) throw new Error('Failed to fetch watchlist');
      return response.json();
    }
  );

  const removeFromWatchlistMutation = useMutation(
    async (productId: number) => {
      await productService.removeFromWatchlist(productId);
    },
    {
      onSuccess: () => {
        queryClient.invalidateQueries('watchlist');
        toast.success('Removed from watchlist');
      },
      onError: (error: any) => {
        toast.error(error.response?.data?.message || 'Failed to remove from watchlist');
      }
    }
  );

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

  const getPriceChange = (currentPrice: number, priceWhenAdded: number) => {
    const change = currentPrice - priceWhenAdded;
    const percentage = ((change / priceWhenAdded) * 100).toFixed(1);
    return { change, percentage };
  };

  if (error) {
    return (
      <div className="text-center py-12">
        <p className="text-red-600">Error loading watchlist. Please try again.</p>
      </div>
    );
  }

  return (
    <div className="max-w-7xl mx-auto">
      {/* Header */}
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-4">My Watchlist</h1>
        <p className="text-gray-600">Track your favorite products and get notified when prices drop</p>
      </div>

      {/* Results */}
      {isLoading ? (
        <div className="flex justify-center py-12">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
        </div>
      ) : watchlist && watchlist.length > 0 ? (
        <>
          <div className="mb-6">
            <h2 className="text-xl font-semibold text-gray-800">
              {watchlist.length} products in your watchlist
            </h2>
          </div>
          
          <div className="space-y-6">
            {watchlist.map((item: WatchlistItem) => {
              const priceChange = getPriceChange(item.product.currentPrice, item.priceWhenAdded);
              const isPriceDrop = priceChange.change < 0;
              
              return (
                <div key={item.id} className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-lg transition-shadow">
                  <div className="flex flex-col md:flex-row">
                    {/* Product Image */}
                    <div className="md:w-48 h-48 md:h-auto">
                      <img
                        src={item.product.imageUrl || '/placeholder-product.jpg'}
                        alt={item.product.name}
                        className="w-full h-full object-cover"
                        onError={(e) => {
                          (e.target as HTMLImageElement).src = '/placeholder-product.jpg';
                        }}
                      />
                    </div>
                    
                    {/* Product Details */}
                    <div className="flex-1 p-6">
                      <div className="flex justify-between items-start mb-4">
                        <div className="flex-1">
                          <h3 className="text-xl font-semibold text-gray-800 mb-2">
                            {item.product.name}
                          </h3>
                          
                          <div className="flex items-center gap-4 mb-2">
                            <span className={`px-2 py-1 rounded text-xs font-medium ${getPlatformColor(item.product.platform)}`}>
                              {item.product.platform}
                            </span>
                            
                            {item.product.brand && (
                              <span className="text-sm text-gray-600">{item.product.brand}</span>
                            )}
                            
                            <span className="text-sm text-gray-500">
                              Added {new Date(item.addedAt).toLocaleDateString()}
                            </span>
                          </div>
                          
                          <div className="flex items-center mb-4">
                            {item.product.rating > 0 && (
                              <>
                                <Star className="h-4 w-4 text-yellow-400 fill-current" />
                                <span className="text-sm text-gray-600 ml-1">
                                  {item.product.rating.toFixed(1)} ({item.product.reviewCount || 0} reviews)
                                </span>
                              </>
                            )}
                          </div>
                        </div>
                        
                        <button
                          onClick={() => removeFromWatchlistMutation.mutate(item.product.id)}
                          className="text-red-500 hover:text-red-700 p-2"
                          title="Remove from watchlist"
                        >
                          <Trash2 className="h-5 w-5" />
                        </button>
                      </div>
                      
                      {/* Price Information */}
                      <div className="flex items-center justify-between mb-4">
                        <div>
                          <div className="flex items-center gap-2">
                            <span className="text-2xl font-bold text-green-600">
                              ₹{item.product.currentPrice.toLocaleString()}
                            </span>
                            {item.product.originalPrice > item.product.currentPrice && (
                              <span className="text-sm text-gray-500 line-through">
                                ₹{item.product.originalPrice.toLocaleString()}
                              </span>
                            )}
                          </div>
                          
                          <div className="flex items-center gap-2 mt-1">
                            <span className="text-sm text-gray-600">
                              Price when added: ₹{item.priceWhenAdded.toLocaleString()}
                            </span>
                            {priceChange.change !== 0 && (
                              <div className={`flex items-center gap-1 text-sm font-medium ${
                                isPriceDrop ? 'text-green-600' : 'text-red-600'
                              }`}>
                                {isPriceDrop ? <TrendingDown className="h-4 w-4" /> : <TrendingUp className="h-4 w-4" />}
                                <span>
                                  {isPriceDrop ? '↓' : '↑'} ₹{Math.abs(priceChange.change).toLocaleString()} ({priceChange.percentage}%)
                                </span>
                              </div>
                            )}
                          </div>
                        </div>
                        
                        <div className="text-right">
                          <div className="text-sm text-gray-600 mb-1">Alert Threshold</div>
                          <div className="text-lg font-semibold text-blue-600">
                            {item.alertThreshold}%
                          </div>
                        </div>
                      </div>
                      
                      {/* Actions */}
                      <div className="flex gap-3">
                        <a
                          href={item.product.affiliateUrl}
                          target="_blank"
                          rel="noopener noreferrer"
                          className="flex-1 bg-blue-600 text-white py-2 px-4 rounded-lg hover:bg-blue-700 text-center font-medium flex items-center justify-center gap-2"
                        >
                          <ShoppingCart className="h-4 w-4" />
                          Buy Now
                        </a>
                        <a
                          href={item.product.productUrl}
                          target="_blank"
                          rel="noopener noreferrer"
                          className="bg-gray-100 text-gray-600 py-2 px-4 rounded-lg hover:bg-gray-200 flex items-center justify-center gap-2"
                        >
                          <ExternalLink className="h-4 w-4" />
                          View Product
                        </a>
                      </div>
                    </div>
                  </div>
                </div>
              );
            })}
          </div>
        </>
      ) : (
        <div className="text-center py-12">
          <Heart className="h-16 w-16 text-gray-400 mx-auto mb-4" />
          <h3 className="text-xl font-semibold text-gray-800 mb-2">Your watchlist is empty</h3>
          <p className="text-gray-600 mb-6">Start adding products to track their prices and get notified of deals!</p>
          <a
            href="/search"
            className="bg-blue-600 text-white px-6 py-3 rounded-lg hover:bg-blue-700 font-medium"
          >
            Browse Products
          </a>
        </div>
      )}
    </div>
  );
};

export default Watchlist;
