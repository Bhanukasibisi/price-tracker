#!/bin/bash

set -e

echo "🚀 Building Price Tracker Application..."
echo ""

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check prerequisites
echo "📋 Checking prerequisites..."

if ! command -v java &> /dev/null; then
    echo -e "${RED}❌ Java is not installed${NC}"
    exit 1
fi
echo -e "${GREEN}✅ Java found:$(java -version 2>&1 | head -n 1)${NC}"

if ! command -v mvn &> /dev/null; then
    echo -e "${RED}❌ Maven is not installed${NC}"
    exit 1
fi
echo -e "${GREEN}✅ Maven found: $(mvn -version | head -n 1)${NC}"

if ! command -v node &> /dev/null; then
    echo -e "${RED}❌ Node.js is not installed${NC}"
    exit 1
fi
echo -e "${GREEN}✅ Node.js found: $(node --version)${NC}"

if ! command -v npm &> /dev/null; then
    echo -e "${RED}❌ npm is not installed${NC}"
    exit 1
fi
echo -e "${GREEN}✅ npm found: $(npm --version)${NC}"

echo ""
echo "🔨 Building Backend..."
cd backend
mvn clean package -DskipTests
if [ $? -eq 0 ]; then
    echo -e "${GREEN}✅ Backend build successful!${NC}"
else
    echo -e "${RED}❌ Backend build failed!${NC}"
    exit 1
fi
cd ..

echo ""
echo "🔨 Building Frontend..."
cd frontend
npm install
if [ $? -eq 0 ]; then
    echo -e "${GREEN}✅ Frontend dependencies installed!${NC}"
else
    echo -e "${RED}❌ Frontend dependencies installation failed!${NC}"
    exit 1
fi

npm run build
if [ $? -eq 0 ]; then
    echo -e "${GREEN}✅ Frontend build successful!${NC}"
else
    echo -e "${RED}❌ Frontend build failed!${NC}"
    exit 1
fi
cd ..

echo ""
echo -e "${GREEN}🎉 Build completed successfully!${NC}"
echo ""
echo "📋 Next steps:"
echo "1. Set up PostgreSQL database: createdb pricetracker"
echo "2. Configure backend/src/main/resources/application.properties"
echo "3. Run backend: cd backend && mvn spring-boot:run"
echo "4. Run frontend: cd frontend && npm start"
echo ""
echo "📚 See SETUP_GUIDE.md for detailed instructions!"
