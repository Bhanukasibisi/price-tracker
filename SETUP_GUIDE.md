# Setup Guide for Price Tracker Application

## Prerequisites

Before you begin, make sure you have the following installed:

1. **Java 17 or higher**
   ```bash
   java -version
   ```

2. **Maven 3.6 or higher**
   ```bash
   mvn -version
   ```

3. **Node.js 16 or higher & npm**
   ```bash
   node --version
   npm --version
   ```

4. **PostgreSQL 12 or higher**
   ```bash
   psql --version
   ```

## Step 1: Database Setup

1. Start PostgreSQL service
2. Create the database:
   ```bash
   createdb pricetracker
   ```

3. Verify database creation:
   ```bash
   psql -l | grep pricetracker
   ```

## Step 2: Backend Configuration

1. Navigate to backend directory:
   ```bash
   cd backend
   ```

2. Update `src/main/resources/application.properties` with your credentials:
   ```properties
   # Database
   spring.datasource.url=jdbc:postgresql://localhost:5432/pricetracker
   spring.datasource.username=YOUR_DB_USERNAME
   spring.datasource.password=YOUR_DB_PASSWORD
   
   # JWT Secret (change this!)
   jwt.secret=yourSecretKeyHere123456789
   
   # Email (for notifications)
   spring.mail.host=smtp.gmail.com
   spring.mail.port=587
   spring.mail.username=your-email@gmail.com
   spring.mail.password=your-app-password
   ```

3. **Note**: You'll add Amazon and Flipkart API keys later after getting approved

## Step 3: Build Backend

```bash
cd backend
mvn clean install -DskipTests
```

## Step 4: Frontend Setup

1. Navigate to frontend directory:
   ```bash
   cd ../frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Create `.env` file if it doesn't exist:
   ```bash
   echo "REACT_APP_API_URL=http://localhost:8080/api" > .env
   ```

## Step 5: Run the Application

### Start Backend (Terminal 1):
```bash
cd backend
mvn spring-boot:run
```

Backend will start on: http://localhost:8080

### Start Frontend (Terminal 2):
```bash
cd frontend
npm start
```

Frontend will start on: http://localhost:3000

## Step 6: Test the Application

1. Open browser to http://localhost:3000
2. Register a new account
3. Try searching for products (will work with mock data until you add API keys)
4. Add products to watchlist
5. Check notifications

## Step 7: Get API Keys (For Production)

### Amazon Associates:
1. Deploy your frontend to Vercel/Netlify first (see deployment guide below)
2. Go to https://affiliate-program.amazon.com/
3. Sign up with your deployed website URL
4. Wait for approval (1-3 days)
5. Get your Access Key, Secret Key, and Associate Tag
6. Add to `application.properties`:
   ```properties
   amazon.api.access.key=YOUR_KEY
   amazon.api.secret.key=YOUR_SECRET
   amazon.associate.tag=YOUR_TAG
   ```

### Flipkart Affiliate:
1. Go to https://affiliate.flipkart.com/
2. Register with your website URL
3. Get API credentials
4. Add to `application.properties`:
   ```properties
   flipkart.api.affiliate.id=YOUR_ID
   flipkart.api.affiliate.token=YOUR_TOKEN
   ```

## Quick Deployment to Vercel (to get website URL)

```bash
# Install Vercel CLI
npm install -g vercel

# Deploy frontend
cd frontend
vercel

# Follow prompts, get your URL like: https://price-tracker-xyz.vercel.app
```

Use this URL to register for Amazon Associates and Flipkart Affiliate programs!

## Troubleshooting

### Port Already in Use:
```bash
# Kill process on port 8080 (backend)
lsof -ti:8080 | xargs kill -9

# Kill process on port 3000 (frontend)
lsof -ti:3000 | xargs kill -9
```

### Database Connection Issues:
```bash
# Check if PostgreSQL is running
pg_isready

# Restart PostgreSQL (macOS)
brew services restart postgresql

# Restart PostgreSQL (Linux)
sudo systemctl restart postgresql
```

### Maven Build Fails:
```bash
# Clean and rebuild
mvn clean
mvn install -DskipTests
```

### npm Install Fails:
```bash
# Clear cache and reinstall
npm cache clean --force
rm -rf node_modules package-lock.json
npm install
```

## Development vs Production

### Development Mode:
- Uses `application.properties` or `application-dev.properties`
- Database: local PostgreSQL
- Runs on localhost

### Production Mode:
- Uses `application-prod.properties` or environment variables
- Database: managed PostgreSQL (Railway, Supabase, etc.)
- Deployed on cloud platforms

## Next Steps

1. ✅ Get application running locally
2. ✅ Deploy frontend to get website URL
3. ✅ Register for affiliate programs
4. ✅ Add API keys to configuration
5. ✅ Deploy full application
6. ✅ Start earning commissions!

## Support

If you encounter any issues:
1. Check the logs in terminal
2. Verify all prerequisites are installed
3. Ensure database is running
4. Check that all ports are available
5. Review the README.md for additional information
