#!/bin/bash

echo "🚀 Setting up Price Tracker Application..."

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17 or higher."
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven 3.6 or higher."
    exit 1
fi

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo "❌ Node.js is not installed. Please install Node.js 16 or higher."
    exit 1
fi

# Check if PostgreSQL is installed
if ! command -v psql &> /dev/null; then
    echo "❌ PostgreSQL is not installed. Please install PostgreSQL 12 or higher."
    exit 1
fi

echo "✅ All prerequisites are installed!"

# Setup backend
echo "🔧 Setting up backend..."
cd backend

# Create database
echo "📊 Creating database..."
createdb pricetracker 2>/dev/null || echo "Database might already exist"

# Build backend
echo "🏗️ Building backend..."
mvn clean install -DskipTests

cd ..

# Setup frontend
echo "🔧 Setting up frontend..."
cd frontend

# Install dependencies
echo "📦 Installing frontend dependencies..."
npm install

cd ..

echo "✅ Setup complete!"
echo ""
echo "📋 Next steps:"
echo "1. Configure your API keys in backend/src/main/resources/application.properties"
echo "2. Set up your database credentials"
echo "3. Configure email settings for notifications"
echo "4. Start the backend: cd backend && mvn spring-boot:run"
echo "5. Start the frontend: cd frontend && npm start"
echo ""
echo "🌐 Application will be available at:"
echo "   Frontend: http://localhost:3000"
echo "   Backend:  http://localhost:8080"
echo ""
echo "📚 Check README.md for detailed setup instructions!"
