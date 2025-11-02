#!/bin/bash

echo "🔍 Checking Prerequisites for Price Tracker Application..."
echo ""

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check Java
echo "Checking Java..."
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | head -n 1)
    echo -e "${GREEN}✅ Java found: $JAVA_VERSION${NC}"
else
    echo -e "${RED}❌ Java not found${NC}"
    echo "   Install: brew install openjdk@17"
fi

# Check Maven
echo "Checking Maven..."
if command -v mvn &> /dev/null; then
    MAVEN_VERSION=$(mvn -version | head -n 1)
    echo -e "${GREEN}✅ Maven found: $MAVEN_VERSION${NC}"
else
    echo -e "${RED}❌ Maven not found${NC}"
    echo "   Install: brew install maven"
fi

# Check Node.js
echo "Checking Node.js..."
if command -v node &> /dev/null; then
    NODE_VERSION=$(node --version)
    echo -e "${GREEN}✅ Node.js found: $NODE_VERSION${NC}"
else
    echo -e "${RED}❌ Node.js not found${NC}"
    echo "   Install: brew install node"
fi

# Check npm
echo "Checking npm..."
if command -v npm &> /dev/null; then
    NPM_VERSION=$(npm --version)
    echo -e "${GREEN}✅ npm found: $NPM_VERSION${NC}"
else
    echo -e "${RED}❌ npm not found${NC}"
    echo "   Install: brew install node (includes npm)"
fi

# Check PostgreSQL
echo "Checking PostgreSQL..."
if command -v psql &> /dev/null; then
    PSQL_VERSION=$(psql --version)
    echo -e "${GREEN}✅ PostgreSQL found: $PSQL_VERSION${NC}"
else
    echo -e "${RED}❌ PostgreSQL not found${NC}"
    echo "   Install: brew install postgresql"
fi

# Check Homebrew
echo "Checking Homebrew..."
if command -v brew &> /dev/null; then
    BREW_VERSION=$(brew --version | head -n 1)
    echo -e "${GREEN}✅ Homebrew found: $BREW_VERSION${NC}"
else
    echo -e "${RED}❌ Homebrew not found${NC}"
    echo "   Install: /bin/bash -c \"\$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)\""
fi

echo ""
echo "📋 Summary:"
echo "If you see any ❌ above, you need to install those tools first."
echo "See INSTALL_PREREQUISITES.md for detailed installation instructions."
echo ""
echo "Once all tools are installed, run: ./build.sh"
