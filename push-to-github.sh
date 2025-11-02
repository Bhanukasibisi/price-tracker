#!/bin/bash

# Script to push Price Tracker project to GitHub
# Usage: ./push-to-github.sh YOUR_GITHUB_USERNAME REPO_NAME

set -e

# Colors
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo -e "${BLUE}🚀 Price Tracker - GitHub Push Script${NC}"
echo "=================================="
echo ""

# Check if git is installed
if ! command -v git &> /dev/null; then
    echo "❌ Git is not installed. Please install Git first."
    exit 1
fi

# Get GitHub username
if [ -z "$1" ]; then
    echo -e "${YELLOW}⚠️  GitHub username not provided${NC}"
    read -p "Enter your GitHub username: " GITHUB_USERNAME
else
    GITHUB_USERNAME=$1
fi

# Get repository name
if [ -z "$2" ]; then
    REPO_NAME="price-tracker"
    echo -e "${YELLOW}Using default repository name: ${REPO_NAME}${NC}"
    read -p "Press Enter to continue or type a different name: " custom_name
    if [ ! -z "$custom_name" ]; then
        REPO_NAME=$custom_name
    fi
else
    REPO_NAME=$2
fi

echo ""
echo -e "${BLUE}Configuration:${NC}"
echo "  GitHub Username: $GITHUB_USERNAME"
echo "  Repository Name: $REPO_NAME"
echo ""
read -p "Create repository on GitHub first? (y/n): " create_repo

if [ "$create_repo" = "y" ] || [ "$create_repo" = "Y" ]; then
    echo ""
    echo "📝 Please create the repository on GitHub:"
    echo "   1. Go to https://github.com/new"
    echo "   2. Repository name: $REPO_NAME"
    echo "   3. Leave it empty (no README, .gitignore, or license)"
    echo "   4. Click 'Create repository'"
    echo ""
    read -p "Press Enter once you've created the repository..."
fi

echo ""
echo -e "${BLUE}Initializing Git repository...${NC}"

# Initialize git if not already done
if [ ! -d ".git" ]; then
    git init
    echo "✅ Git repository initialized"
else
    echo "✅ Git repository already exists"
fi

# Check if .gitignore exists
if [ ! -f ".gitignore" ]; then
    echo "⚠️  .gitignore not found. Creating one..."
    # Create basic .gitignore
    cat > .gitignore << EOF
# Dependencies
node_modules/
backend/target/
frontend/build/

# Environment files
.env
*.env
.env.local

# IDE
.idea/
.vscode/
*.iml

# OS
.DS_Store
Thumbs.db
EOF
fi

echo ""
echo -e "${BLUE}Adding files to Git...${NC}"
git add .
echo "✅ Files added"

echo ""
echo -e "${BLUE}Creating initial commit...${NC}"
git commit -m "Initial commit: Price Tracker application with React frontend and Spring Boot backend" || {
    echo "⚠️  No changes to commit (repository may already be up to date)"
}

echo ""
echo -e "${BLUE}Setting up remote repository...${NC}"

# Remove existing origin if it exists
git remote remove origin 2>/dev/null || true

# Add new origin
git remote add origin "https://github.com/$GITHUB_USERNAME/$REPO_NAME.git"
echo "✅ Remote added: https://github.com/$GITHUB_USERNAME/$REPO_NAME.git"

echo ""
echo -e "${BLUE}Renaming branch to main...${NC}"
git branch -M main
echo "✅ Branch renamed to main"

echo ""
echo -e "${YELLOW}⚠️  Next step: Push to GitHub${NC}"
echo ""
echo "Run this command to push:"
echo -e "${GREEN}git push -u origin main${NC}"
echo ""
echo "Or I can try to push now (you'll need to authenticate):"
read -p "Push now? (y/n): " push_now

if [ "$push_now" = "y" ] || [ "$push_now" = "Y" ]; then
    echo ""
    echo -e "${BLUE}Pushing to GitHub...${NC}"
    git push -u origin main || {
        echo ""
        echo "❌ Push failed. You may need to:"
        echo "   1. Create the repository on GitHub first"
        echo "   2. Authenticate with GitHub (use Personal Access Token)"
        echo "   3. Or use SSH: git remote set-url origin git@github.com:$GITHUB_USERNAME/$REPO_NAME.git"
        exit 1
    }
    echo ""
    echo -e "${GREEN}✅ Successfully pushed to GitHub!${NC}"
    echo ""
    echo "Repository URL: https://github.com/$GITHUB_USERNAME/$REPO_NAME"
else
    echo ""
    echo "📝 To push manually, run:"
    echo "   git push -u origin main"
fi

echo ""
echo -e "${GREEN}✅ Setup complete!${NC}"
