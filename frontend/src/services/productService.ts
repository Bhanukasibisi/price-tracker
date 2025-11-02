import axios, { InternalAxiosRequestConfig } from 'axios';

const API_BASE_URL = (process as any).env?.REACT_APP_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests if available
api.interceptors.request.use((config: InternalAxiosRequestConfig) => {
  const token = localStorage.getItem('token');
  if (token && config.headers) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export interface ProductSearchDto {
  id: string;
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
  dealType: string;
}

export interface WatchlistRequest {
  productId: number;
  alertThreshold?: number;
}

export const productService = {
  async searchProducts(query: string): Promise<ProductSearchDto[]> {
    const response = await api.get<ProductSearchDto[]>(`/products/search?q=${encodeURIComponent(query)}`);
    return response.data;
  },

  async getDeals(minDiscount: number = 30): Promise<ProductSearchDto[]> {
    const response = await api.get<ProductSearchDto[]>(`/products/deals?minDiscount=${minDiscount}`);
    return response.data;
  },

  async getActiveDeals(): Promise<ProductSearchDto[]> {
    const response = await api.get<ProductSearchDto[]>('/products/active-deals');
    return response.data;
  },

  async addToWatchlist(productId: number, alertThreshold: number = 10): Promise<void> {
    await api.post('/watchlist', { productId, alertThreshold });
  },

  async removeFromWatchlist(productId: number): Promise<void> {
    await api.delete(`/watchlist/${productId}`);
  }
};
