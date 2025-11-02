#!/bin/bash

# Price Tracker Deployment Script
# This script helps deploy the application to various platforms

set -e

echo "🚀 Price Tracker Deployment Script"
echo "=================================="

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Check if required tools are installed
check_prerequisites() {
    print_status "Checking prerequisites..."
    
    # Check for Node.js
    if ! command -v node &> /dev/null; then
        print_error "Node.js is not installed. Please install Node.js first."
        exit 1
    fi
    
    # Check for npm
    if ! command -v npm &> /dev/null; then
        print_error "npm is not installed. Please install npm first."
        exit 1
    fi
    
    # Check for Java
    if ! command -v java &> /dev/null; then
        print_error "Java is not installed. Please install Java first."
        exit 1
    fi
    
    # Check for Maven
    if ! command -v mvn &> /dev/null; then
        print_error "Maven is not installed. Please install Maven first."
        exit 1
    fi
    
    print_success "All prerequisites are installed!"
}

# Build the application
build_application() {
    print_status "Building the application..."
    
    # Build backend
    print_status "Building backend..."
    cd backend
    source "/Users/kasibisibhanuprakash/.sdkman/bin/sdkman-init.sh" 2>/dev/null || true
    mvn clean package -DskipTests
    print_success "Backend built successfully!"
    
    # Build frontend
    print_status "Building frontend..."
    cd ../frontend
    export NVM_DIR="$HOME/.nvm" && [ -s "$NVM_DIR/nvm.sh" ] && \. "$NVM_DIR/nvm.sh"
    npm run build
    print_success "Frontend built successfully!"
    
    cd ..
}

# Deploy to Vercel (Frontend)
deploy_frontend_vercel() {
    print_status "Deploying frontend to Vercel..."
    
    # Check if Vercel CLI is installed
    if ! command -v vercel &> /dev/null; then
        print_status "Installing Vercel CLI..."
        npm install -g vercel
    fi
    
    cd frontend
    
    # Create vercel.json if it doesn't exist
    if [ ! -f vercel.json ]; then
        cat > vercel.json << EOF
{
  "version": 2,
  "builds": [
    {
      "src": "build/**/*",
      "use": "@vercel/static"
    }
  ],
  "routes": [
    {
      "src": "/(.*)",
      "dest": "/build/$1"
    }
  ]
}
EOF
    fi
    
    print_status "Deploying to Vercel..."
    vercel --prod
    
    print_success "Frontend deployed to Vercel!"
    print_warning "Please note the deployment URL for Amazon Associates registration"
}

# Deploy to Netlify (Alternative)
deploy_frontend_netlify() {
    print_status "Deploying frontend to Netlify..."
    
    # Check if Netlify CLI is installed
    if ! command -v netlify &> /dev/null; then
        print_status "Installing Netlify CLI..."
        npm install -g netlify-cli
    fi
    
    cd frontend
    
    # Create netlify.toml if it doesn't exist
    if [ ! -f netlify.toml ]; then
        cat > netlify.toml << EOF
[build]
  publish = "build"
  command = "npm run build"

[[redirects]]
  from = "/*"
  to = "/index.html"
  status = 200
EOF
    fi
    
    print_status "Deploying to Netlify..."
    netlify deploy --prod --dir=build
    
    print_success "Frontend deployed to Netlify!"
    print_warning "Please note the deployment URL for Amazon Associates registration"
}

# Deploy backend to Railway
deploy_backend_railway() {
    print_status "Deploying backend to Railway..."
    
    # Check if Railway CLI is installed
    if ! command -v railway &> /dev/null; then
        print_status "Installing Railway CLI..."
        npm install -g @railway/cli
    fi
    
    cd backend
    
    # Create railway.json if it doesn't exist
    if [ ! -f railway.json ]; then
        cat > railway.json << EOF
{
  "$schema": "https://railway.app/railway.schema.json",
  "build": {
    "builder": "NIXPACKS"
  },
  "deploy": {
    "startCommand": "java -jar target/price-tracker-backend-0.0.1-SNAPSHOT.jar",
    "restartPolicyType": "ON_FAILURE",
    "restartPolicyMaxRetries": 10
  }
}
EOF
    fi
    
    print_status "Deploying to Railway..."
    railway login
    railway init
    railway up
    
    print_success "Backend deployed to Railway!"
    print_warning "Please note the backend URL and configure environment variables"
}

# Create environment configuration
create_env_config() {
    print_status "Creating environment configuration files..."
    
    # Frontend .env.production
    cat > frontend/.env.production << EOF
REACT_APP_API_URL=https://your-backend-url.railway.app/api
REACT_APP_APP_NAME=Price Tracker
EOF
    
    # Backend environment variables template
    cat > backend/.env.template << EOF
# Database Configuration
SPRING_DATASOURCE_URL=jdbc:postgresql://your-db-host:5432/pricetracker
SPRING_DATASOURCE_USERNAME=your_db_username
SPRING_DATASOURCE_PASSWORD=your_db_password

# JWT Configuration
JWT_SECRET=your-super-secret-jwt-key-here
JWT_EXPIRATION=86400000

# Amazon API Configuration
AMAZON_API_ACCESS_KEY=your_amazon_access_key
AMAZON_API_SECRET_KEY=your_amazon_secret_key
AMAZON_API_ASSOCIATE_TAG=your_associate_tag
AMAZON_API_REGION=us-east-1
AMAZON_API_ENDPOINT=https://webservices.amazon.com/paapi5/searchitems

# Flipkart API Configuration
FLIPKART_API_AFFILIATE_ID=your_flipkart_affiliate_id
FLIPKART_API_AFFILIATE_TOKEN=your_flipkart_affiliate_token
FLIPKART_API_BASE_URL=https://affiliate-api.flipkart.net/affiliate/api

# Email Configuration
SPRING_MAIL_HOST=smtp.gmail.com
SPRING_MAIL_PORT=587
SPRING_MAIL_USERNAME=your_email@gmail.com
SPRING_MAIL_PASSWORD=your_app_password
SPRING_MAIL_PROPERTIES_MAIL_SMTP_AUTH=true
SPRING_MAIL_PROPERTIES_MAIL_SMTP_STARTTLS_ENABLE=true

# Server Configuration
SERVER_PORT=8080
EOF
    
    print_success "Environment configuration files created!"
    print_warning "Please update the values in these files with your actual credentials"
}

# Main deployment menu
show_menu() {
    echo ""
    echo "Deployment Options:"
    echo "1. Deploy Frontend to Vercel"
    echo "2. Deploy Frontend to Netlify"
    echo "3. Deploy Backend to Railway"
    echo "4. Create Environment Configuration"
    echo "5. Deploy Everything (Frontend + Backend)"
    echo "6. Exit"
    echo ""
    read -p "Select an option (1-6): " choice
    
    case $choice in
        1)
            check_prerequisites
            build_application
            deploy_frontend_vercel
            ;;
        2)
            check_prerequisites
            build_application
            deploy_frontend_netlify
            ;;
        3)
            check_prerequisites
            build_application
            deploy_backend_railway
            ;;
        4)
            create_env_config
            ;;
        5)
            check_prerequisites
            build_application
            create_env_config
            deploy_frontend_vercel
            deploy_backend_railway
            ;;
        6)
            print_status "Exiting..."
            exit 0
            ;;
        *)
            print_error "Invalid option. Please try again."
            show_menu
            ;;
    esac
}

# Run the script
main() {
    echo "Welcome to Price Tracker Deployment!"
    echo "This script will help you deploy your application to various platforms."
    echo ""
    
    show_menu
}

# Execute main function
main
