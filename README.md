# Price Tracker & Deal Finder

A comprehensive web application that tracks product prices across multiple e-commerce platforms (Amazon, Flipkart) and notifies users when prices drop, helping them find the best deals and save money.

## 🚀 Features

### Core Functionality
- **Multi-Platform Search**: Search products across Amazon and Flipkart simultaneously
- **Price Tracking**: Monitor price changes for products in your watchlist
- **Deal Detection**: Automatically detect and categorize deals (Regular, Good, Loot Deals)
- **Smart Notifications**: Get email and in-app notifications when prices drop
- **Affiliate Integration**: Direct links to purchase products with affiliate tracking

### User Experience
- **Modern UI**: Clean, responsive design built with React and Tailwind CSS
- **Real-time Updates**: Live price monitoring with scheduled checks every 2 hours
- **User Authentication**: Secure login/registration with JWT tokens
- **Personalized Watchlist**: Track your favorite products with custom alert thresholds
- **Deal Browsing**: Browse all active deals sorted by discount percentage

## 🏗️ Architecture

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.2.0 with Java 17
- **Database**: PostgreSQL with JPA/Hibernate
- **Security**: Spring Security with JWT authentication
- **APIs**: RESTful APIs for all operations
- **Scheduling**: Spring Scheduler for automated price checks
- **Email**: JavaMail for notification delivery

### Frontend (React)
- **Framework**: React 18 with TypeScript
- **Styling**: Tailwind CSS for modern, responsive design
- **State Management**: React Query for server state management
- **Routing**: React Router for navigation
- **Forms**: React Hook Form for form handling
- **Notifications**: React Hot Toast for user feedback

### External Integrations
- **Amazon Product Advertising API**: For Amazon product data and pricing
- **Flipkart Affiliate API**: For Flipkart product data and pricing
- **Email Service**: SMTP integration for notifications

## 📁 Project Structure

```
/cursor
├── backend/                    # Spring Boot application
│   ├── src/main/java/com/pricetracker/
│   │   ├── config/            # Configuration classes
│   │   ├── controller/        # REST controllers
│   │   ├── service/           # Business logic services
│   │   ├── model/             # JPA entities
│   │   ├── repository/        # Data repositories
│   │   ├── scheduler/         # Price checking jobs
│   │   ├── dto/               # Data transfer objects
│   │   └── util/              # Utility classes
│   └── src/main/resources/
│       └── application.properties
├── frontend/                   # React application
│   ├── src/
│   │   ├── components/        # Reusable UI components
│   │   ├── pages/             # Main application pages
│   │   ├── services/          # API service layer
│   │   ├── hooks/             # Custom React hooks
│   │   └── App.tsx
│   └── package.json
└── README.md
```

## 🛠️ Setup Instructions

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- PostgreSQL 12 or higher
- Maven 3.6 or higher

### Backend Setup

1. **Clone and navigate to backend directory**:
   ```bash
   cd backend
   ```

2. **Configure database**:
   - Create a PostgreSQL database named `pricetracker`
   - Update `application.properties` with your database credentials

3. **Configure API keys**:
   - Get Amazon Associates API credentials
   - Get Flipkart Affiliate API credentials
   - Update `application.properties` with your API keys

4. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

### Frontend Setup

1. **Navigate to frontend directory**:
   ```bash
   cd frontend
   ```

2. **Install dependencies**:
   ```bash
   npm install
   ```

3. **Start the development server**:
   ```bash
   npm start
   ```

## 🔧 Configuration

### Backend Configuration (`application.properties`)

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/pricetracker
spring.datasource.username=your_db_user
spring.datasource.password=your_db_password

# Amazon API
amazon.api.access.key=YOUR_AMAZON_ACCESS_KEY
amazon.api.secret.key=YOUR_AMAZON_SECRET_KEY
amazon.associate.tag=YOUR_ASSOCIATE_TAG

# Flipkart API
flipkart.api.affiliate.id=YOUR_FLIPKART_ID
flipkart.api.affiliate.token=YOUR_FLIPKART_TOKEN

# Email
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password

# JWT
jwt.secret=your-secret-key
jwt.expiration=86400000

# Scheduler
price.check.cron=0 0 */2 * * *
price.drop.threshold=10
```

### Frontend Configuration

Create a `.env` file in the frontend directory:
```env
REACT_APP_API_URL=http://localhost:8080/api
```

## 📊 API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login

### Products
- `GET /api/products/search?q={query}` - Search products
- `GET /api/products/deals?minDiscount={discount}` - Get deals
- `GET /api/products/active-deals` - Get active deals

### Watchlist (Protected)
- `GET /api/watchlist` - Get user's watchlist
- `POST /api/watchlist` - Add product to watchlist
- `DELETE /api/watchlist/{productId}` - Remove from watchlist

### Notifications (Protected)
- `GET /api/notifications` - Get user notifications
- `PUT /api/notifications/{id}/read` - Mark as read
- `DELETE /api/notifications/{id}` - Delete notification

## 💰 Monetization

The application generates revenue through affiliate commissions:
- **Amazon Associates**: 2-10% commission on purchases
- **Flipkart Affiliate**: 2-8% commission on purchases
- Users click "Buy Now" buttons which redirect to affiliate links
- Commissions are earned when users complete purchases

## 🔄 How It Works

1. **Product Search**: Users search for products across multiple platforms
2. **Watchlist Management**: Users add products to their personal watchlist
3. **Price Monitoring**: System checks prices every 2 hours via scheduled jobs
4. **Deal Detection**: Price drops are analyzed and categorized
5. **Notifications**: Users receive alerts via email and in-app notifications
6. **Purchase Flow**: Users click affiliate links to purchase products

## 🚀 Deployment

### Backend Deployment
- Deploy to cloud platforms like Railway, Render, or AWS
- Use managed PostgreSQL services
- Configure environment variables for production

### Frontend Deployment
- Deploy to Vercel, Netlify, or similar platforms
- Configure build settings and environment variables
- Set up custom domain if needed

## 📈 Future Enhancements

- **Additional Platforms**: Support for Myntra, Ajio, and other e-commerce sites
- **Price History Charts**: Visual representation of price trends
- **Advanced Filters**: Category, brand, and price range filters
- **Social Features**: Share deals with friends
- **Mobile App**: Native mobile applications
- **AI Recommendations**: Personalized product suggestions

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Check the documentation
- Review the API endpoints

---

**Happy Shopping and Saving! 🛍️💰**
