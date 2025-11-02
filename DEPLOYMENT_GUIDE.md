# 🚀 Price Tracker Deployment Guide

## Quick Start

### Option 1: Automated Deployment (Recommended)
```bash
./deploy.sh
```

### Option 2: Manual Deployment

## Frontend Deployment (For Amazon Associates URL)

### Deploy to Vercel (Recommended)

1. **Install Vercel CLI:**
   ```bash
   npm install -g vercel
   ```

2. **Deploy:**
   ```bash
   cd frontend
   vercel --prod
   ```

3. **Get your URL:** Vercel will provide a URL like `https://your-app.vercel.app`

### Deploy to Netlify (Alternative)

1. **Install Netlify CLI:**
   ```bash
   npm install -g netlify-cli
   ```

2. **Deploy:**
   ```bash
   cd frontend
   netlify deploy --prod --dir=build
   ```

## Backend Deployment

### Deploy to Railway

1. **Install Railway CLI:**
   ```bash
   npm install -g @railway/cli
   ```

2. **Deploy:**
   ```bash
   cd backend
   railway login
   railway init
   railway up
   ```

### Deploy to Render (Alternative)

1. Connect your GitHub repository to Render
2. Select "Web Service"
3. Set build command: `mvn clean package -DskipTests`
4. Set start command: `java -jar target/price-tracker-backend-0.0.1-SNAPSHOT.jar`

## Database Setup

### Option 1: Railway PostgreSQL (Recommended)
- Railway provides managed PostgreSQL
- Get connection string from Railway dashboard

### Option 2: Supabase (Free tier available)
- Create account at supabase.com
- Create new project
- Get connection details

### Option 3: Render PostgreSQL
- Add PostgreSQL addon in Render dashboard

## Environment Variables

### Frontend (.env.production)
```env
REACT_APP_API_URL=https://your-backend-url.railway.app/api
REACT_APP_APP_NAME=Price Tracker
```

### Backend (Railway Environment Variables)
```env
SPRING_DATASOURCE_URL=jdbc:postgresql://your-db-host:5432/pricetracker
SPRING_DATASOURCE_USERNAME=your_db_username
SPRING_DATASOURCE_PASSWORD=your_db_password
JWT_SECRET=your-super-secret-jwt-key-here
AMAZON_API_ACCESS_KEY=your_amazon_access_key
AMAZON_API_SECRET_KEY=your_amazon_secret_key
AMAZON_API_ASSOCIATE_TAG=your_associate_tag
FLIPKART_API_AFFILIATE_ID=your_flipkart_affiliate_id
FLIPKART_API_AFFILIATE_TOKEN=your_flipkart_affiliate_token
SPRING_MAIL_USERNAME=your_email@gmail.com
SPRING_MAIL_PASSWORD=your_app_password
```

## Step-by-Step Deployment

### 1. Deploy Frontend First (For Amazon Associates)

```bash
# Install Vercel CLI
npm install -g vercel

# Deploy frontend
cd frontend
vercel --prod
```

**Note the URL provided by Vercel - you'll need this for Amazon Associates registration!**

### 2. Get API Keys

#### Amazon Associates
1. Go to [Amazon Associates](https://affiliate-program.amazon.com/)
2. Sign up with your Vercel URL
3. Get Access Key, Secret Key, and Associate Tag

#### Flipkart Affiliate
1. Go to [Flipkart Affiliate](https://affiliate.flipkart.com/)
2. Sign up with your Vercel URL
3. Get Affiliate ID and Token

### 3. Deploy Backend

```bash
# Install Railway CLI
npm install -g @railway/cli

# Deploy backend
cd backend
railway login
railway init
railway up
```

### 4. Configure Database
- Add PostgreSQL service in Railway
- Get connection string
- Update backend environment variables

### 5. Update Frontend API URL
- Update `REACT_APP_API_URL` in frontend
- Redeploy frontend

## Testing Deployment

1. **Frontend:** Visit your Vercel URL
2. **Backend:** Test API endpoints
3. **Database:** Check if tables are created
4. **APIs:** Test product search functionality

## Troubleshooting

### Common Issues

1. **CORS Errors:** Add frontend URL to backend CORS configuration
2. **Database Connection:** Check connection string format
3. **API Keys:** Verify all environment variables are set
4. **Build Failures:** Check logs in deployment platform

### Getting Help

- Check deployment platform logs
- Verify environment variables
- Test API endpoints with Postman
- Check browser console for frontend errors

## Next Steps After Deployment

1. **Register for Amazon Associates** with your Vercel URL
2. **Get API keys** from Amazon and Flipkart
3. **Configure environment variables** in Railway
4. **Test the complete flow**:
   - Search for products
   - Add to watchlist
   - Receive notifications
   - Click affiliate links

## Cost Estimation

- **Vercel:** Free tier (sufficient for testing)
- **Railway:** $5/month for backend + database
- **Domain:** Optional ($10-15/year)
- **Total:** ~$5-10/month for full deployment

## Security Notes

- Never commit API keys to Git
- Use environment variables for all secrets
- Enable HTTPS (automatic with Vercel/Railway)
- Regularly rotate API keys
- Monitor usage and costs
