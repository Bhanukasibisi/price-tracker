import React from 'react';
import { useQuery, useMutation, useQueryClient } from 'react-query';
import toast from 'react-hot-toast';
import { Bell, ExternalLink, Trash2, Check, AlertCircle, TrendingDown, Gift } from 'lucide-react';

interface Notification {
  id: number;
  title: string;
  message: string;
  isRead: boolean;
  createdAt: string;
  notificationType: string;
  priceDropAmount?: number;
  priceDropPercentage?: number;
  product?: {
    id: number;
    name: string;
    imageUrl: string;
    affiliateUrl: string;
    platform: string;
  };
}

const Notifications: React.FC = () => {
  const queryClient = useQueryClient();

  const { data: notifications, isLoading, error } = useQuery(
    'notifications',
    async () => {
      const response = await fetch('/api/notifications', {
        headers: {
          'Authorization': `Bearer ${localStorage.getItem('token')}`
        }
      });
      if (!response.ok) throw new Error('Failed to fetch notifications');
      return response.json();
    }
  );

  const markAsReadMutation = useMutation(
    async (notificationId: number) => {
      const response = await fetch(`/api/notifications/${notificationId}/read`, {
        method: 'PUT',
        headers: {
          'Authorization': `Bearer ${localStorage.getItem('token')}`
        }
      });
      if (!response.ok) throw new Error('Failed to mark as read');
    },
    {
      onSuccess: () => {
        queryClient.invalidateQueries('notifications');
      },
      onError: (error: any) => {
        toast.error('Failed to mark notification as read');
      }
    }
  );

  const deleteNotificationMutation = useMutation(
    async (notificationId: number) => {
      const response = await fetch(`/api/notifications/${notificationId}`, {
        method: 'DELETE',
        headers: {
          'Authorization': `Bearer ${localStorage.getItem('token')}`
        }
      });
      if (!response.ok) throw new Error('Failed to delete notification');
    },
    {
      onSuccess: () => {
        queryClient.invalidateQueries('notifications');
        toast.success('Notification deleted');
      },
      onError: (error: any) => {
        toast.error('Failed to delete notification');
      }
    }
  );

  const getNotificationIcon = (type: string) => {
    switch (type) {
      case 'PRICE_DROP':
        return <TrendingDown className="h-5 w-5 text-green-600" />;
      case 'LOOT_DEAL':
        return <Gift className="h-5 w-5 text-red-600" />;
      case 'PRODUCT_BACK_IN_STOCK':
        return <AlertCircle className="h-5 w-5 text-blue-600" />;
      case 'DEAL_EXPIRING':
        return <AlertCircle className="h-5 w-5 text-orange-600" />;
      default:
        return <Bell className="h-5 w-5 text-gray-600" />;
    }
  };

  const getNotificationBadge = (type: string) => {
    switch (type) {
      case 'PRICE_DROP':
        return <span className="bg-green-100 text-green-800 px-2 py-1 rounded text-xs font-medium">Price Drop</span>;
      case 'LOOT_DEAL':
        return <span className="bg-red-100 text-red-800 px-2 py-1 rounded text-xs font-medium">🔥 Loot Deal</span>;
      case 'PRODUCT_BACK_IN_STOCK':
        return <span className="bg-blue-100 text-blue-800 px-2 py-1 rounded text-xs font-medium">Back in Stock</span>;
      case 'DEAL_EXPIRING':
        return <span className="bg-orange-100 text-orange-800 px-2 py-1 rounded text-xs font-medium">Deal Expiring</span>;
      default:
        return null;
    }
  };

  const formatTimeAgo = (dateString: string) => {
    const date = new Date(dateString);
    const now = new Date();
    const diffInSeconds = Math.floor((now.getTime() - date.getTime()) / 1000);
    
    if (diffInSeconds < 60) return 'Just now';
    if (diffInSeconds < 3600) return `${Math.floor(diffInSeconds / 60)}m ago`;
    if (diffInSeconds < 86400) return `${Math.floor(diffInSeconds / 3600)}h ago`;
    return `${Math.floor(diffInSeconds / 86400)}d ago`;
  };

  if (error) {
    return (
      <div className="text-center py-12">
        <p className="text-red-600">Error loading notifications. Please try again.</p>
      </div>
    );
  }

  return (
    <div className="max-w-4xl mx-auto">
      {/* Header */}
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-800 mb-4">Notifications</h1>
        <p className="text-gray-600">Stay updated with price drops and deals</p>
      </div>

      {/* Results */}
      {isLoading ? (
        <div className="flex justify-center py-12">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
        </div>
      ) : notifications && notifications.length > 0 ? (
        <>
          <div className="mb-6">
            <h2 className="text-xl font-semibold text-gray-800">
              {notifications.length} notifications
            </h2>
          </div>
          
          <div className="space-y-4">
            {notifications.map((notification: Notification) => (
              <div
                key={notification.id}
                className={`bg-white rounded-lg shadow-md p-6 border-l-4 ${
                  notification.isRead ? 'border-gray-300' : 'border-blue-500'
                } ${!notification.isRead ? 'bg-blue-50' : ''}`}
              >
                <div className="flex items-start justify-between">
                  <div className="flex items-start gap-4 flex-1">
                    <div className="flex-shrink-0 mt-1">
                      {getNotificationIcon(notification.notificationType)}
                    </div>
                    
                    <div className="flex-1">
                      <div className="flex items-center gap-2 mb-2">
                        <h3 className={`font-semibold ${!notification.isRead ? 'text-gray-900' : 'text-gray-700'}`}>
                          {notification.title}
                        </h3>
                        {getNotificationBadge(notification.notificationType)}
                        {!notification.isRead && (
                          <span className="bg-blue-500 text-white text-xs px-2 py-1 rounded-full">New</span>
                        )}
                      </div>
                      
                      <p className="text-gray-600 mb-3">{notification.message}</p>
                      
                      {notification.priceDropAmount && (
                        <div className="bg-green-100 text-green-800 px-3 py-2 rounded-lg mb-3">
                          <div className="font-semibold">
                            Price dropped by ₹{notification.priceDropAmount.toLocaleString()}
                            {notification.priceDropPercentage && (
                              <span> ({notification.priceDropPercentage}%)</span>
                            )}
                          </div>
                        </div>
                      )}
                      
                      <div className="flex items-center justify-between">
                        <span className="text-sm text-gray-500">
                          {formatTimeAgo(notification.createdAt)}
                        </span>
                        
                        {notification.product && (
                          <a
                            href={notification.product.affiliateUrl}
                            target="_blank"
                            rel="noopener noreferrer"
                            className="bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 text-sm font-medium flex items-center gap-2"
                          >
                            <ExternalLink className="h-4 w-4" />
                            View Deal
                          </a>
                        )}
                      </div>
                    </div>
                  </div>
                  
                  <div className="flex items-center gap-2 ml-4">
                    {!notification.isRead && (
                      <button
                        onClick={() => markAsReadMutation.mutate(notification.id)}
                        className="text-blue-600 hover:text-blue-800 p-2"
                        title="Mark as read"
                      >
                        <Check className="h-4 w-4" />
                      </button>
                    )}
                    
                    <button
                      onClick={() => deleteNotificationMutation.mutate(notification.id)}
                      className="text-red-500 hover:text-red-700 p-2"
                      title="Delete notification"
                    >
                      <Trash2 className="h-4 w-4" />
                    </button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </>
      ) : (
        <div className="text-center py-12">
          <Bell className="h-16 w-16 text-gray-400 mx-auto mb-4" />
          <h3 className="text-xl font-semibold text-gray-800 mb-2">No notifications yet</h3>
          <p className="text-gray-600 mb-6">You'll receive notifications when prices drop on your watched products!</p>
          <a
            href="/search"
            className="bg-blue-600 text-white px-6 py-3 rounded-lg hover:bg-blue-700 font-medium"
          >
            Start Tracking Products
          </a>
        </div>
      )}
    </div>
  );
};

export default Notifications;
