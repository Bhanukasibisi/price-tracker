# Quick Start Guide

## 🚀 Get Running in 5 Minutes!

### Step 1: Install Dependencies

**Backend:**
```bash
cd backend
mvn clean install -DskipTests
cd ..
```

**Frontend:**
```bash
cd frontend
npm install
cd ..
```

### Step 2: Set Up Database

```bash
# Create database
createdb pricetracker

# Verify
psql -l | grep pricetracker
```

### Step 3: Configure (Minimum Required)

Edit `backend/src/main/resources/application.properties`:

```properties
# Database - Update with your PostgreSQL credentials
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

# JWT Secret - Change this!
jwt.secret=changeThisToASecureRandomString123456

# Email - Add your Gmail app password for notifications
spring.mail.username=your-email@gmail.com  
spring.mail.password=your-gmail-app-password
```

**Note**: Amazon/Flipkart API keys can be added later!

### Step 4: Run!

**Terminal 1 - Backend:**
```bash
cd backend
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd frontend
npm start
```

### Step 5: Test!

Open browser: http://localhost:3000

1. Click "Sign Up" - create an account
2. Try searching (will show sample results without API keys)
3. Browse "Deals" page
4. Add items to watchlist
5. Check notifications

## 🔧 Without API Keys

The app will work with limited functionality:
- ✅ User registration/login
- ✅ UI and navigation
- ✅ Watchlist management
- ✅ Notification system
- ❌ Real product search (needs API keys)
- ❌ Real price tracking (needs API keys)

## 🔑 To Add API Keys Later

1. Deploy frontend first (see deployment section)
2. Register for Amazon Associates & Flipkart Affiliate
3. Add keys to `application.properties`
4. Restart backend

## 🚢 Quick Deploy Frontend (Get Website URL)

```bash
# Install Vercel CLI
npm install -g vercel

# Deploy
cd frontend
vercel login
vercel

# You'll get: https://your-app.vercel.app
```

Use this URL to register for affiliate programs!

## ❗ Troubleshooting

**Port 8080 already in use:**
```bash
lsof -ti:8080 | xargs kill -9
```

**Port 3000 already in use:**
```bash
lsof -ti:3000 | xargs kill -9
```

**Database connection error:**
```bash
# Check PostgreSQL is running
pg_isready

# Mac: Restart PostgreSQL
brew services restart postgresql
```

**npm install errors:**
```bash
cd frontend
rm -rf node_modules package-lock.json
npm install
```

## 📱 What You Get

✅ **Backend (Spring Boot)**
- User authentication with JWT
- RESTful APIs for products, watchlist, notifications
- Scheduled price checking
- Email notifications
- PostgreSQL database

✅ **Frontend (React)**
- Modern responsive UI
- User authentication
- Product search
- Watchlist management
- Deals browsing
- Notifications feed

✅ **Features**
- Multi-platform search (Amazon, Flipkart)
- Price tracking & alerts
- Deal detection (Loot/Good/Regular)
- Email + in-app notifications
- Affiliate link integration

## 🎯 Next Steps

1. ✅ Run locally and test
2. ✅ Deploy frontend to Vercel
3. ✅ Register for affiliate programs
4. ✅ Add API keys
5. ✅ Deploy backend (Railway/Render)
6. ✅ Start earning commissions!

---

**Need detailed instructions? See SETUP_GUIDE.md**

**Having issues? Check README.md**
