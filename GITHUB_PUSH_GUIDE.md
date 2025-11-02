# 🚀 Push Project to GitHub - Step by Step Guide

## Quick Steps

### 1. Initialize Git Repository
```bash
cd /Users/kasibisibhanuprakash/Desktop/cursor
git init
```

### 2. Add All Files
```bash
git add .
```

### 3. Create Initial Commit
```bash
git commit -m "Initial commit: Price Tracker application with React frontend and Spring Boot backend"
```

### 4. Create Repository on GitHub

#### Option A: Via GitHub Website (Recommended)
1. Go to https://github.com
2. Click the **+** icon (top right) → **New repository**
3. Repository name: `price-tracker` (or any name you like)
4. Description: "Price comparison and deal finder application"
5. **Leave it as Public or Private** (your choice)
6. **DO NOT** initialize with README, .gitignore, or license (we already have these)
7. Click **Create repository**

#### Option B: Via GitHub CLI
```bash
gh repo create price-tracker --public --source=. --remote=origin --push
```

### 5. Connect Local Repository to GitHub

After creating the repository on GitHub, GitHub will show you commands. Use these:

```bash
git remote add origin https://github.com/YOUR_USERNAME/price-tracker.git
```

Replace `YOUR_USERNAME` with your actual GitHub username.

### 6. Push to GitHub
```bash
git branch -M main
git push -u origin main
```

## Complete Command Sequence

Copy and paste these commands one by one:

```bash
# Navigate to project directory
cd /Users/kasibisibhanuprakash/Desktop/cursor

# Initialize git
git init

# Add all files
git add .

# Create initial commit
git commit -m "Initial commit: Price Tracker application"

# Add your GitHub repository (REPLACE YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/price-tracker.git

# Rename branch to main
git branch -M main

# Push to GitHub
git push -u origin main
```

## Important Notes

### Files Excluded (in .gitignore)
- `node_modules/` - Frontend dependencies (will be installed with `npm install`)
- `backend/target/` - Maven build artifacts
- `frontend/build/` - Production build (can be regenerated)
- `.env` files - Environment variables with API keys
- IDE configuration files
- OS-specific files (.DS_Store, etc.)

### Files Included
- ✅ All source code
- ✅ Configuration files (package.json, pom.xml)
- ✅ Documentation (README, guides)
- ✅ Deployment configurations
- ✅ Scripts (build.sh, start.sh, etc.)

## Authentication

If you're asked for credentials:
- **Username**: Your GitHub username
- **Password**: Use a **Personal Access Token** (not your GitHub password)
  - Generate at: https://github.com/settings/tokens
  - Select scopes: `repo` (full control of private repositories)

## Alternative: Use SSH

If you have SSH keys set up with GitHub:

```bash
git remote add origin git@github.com:YOUR_USERNAME/price-tracker.git
git push -u origin main
```

## Troubleshooting

### If you get "remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/price-tracker.git
```

### If you get authentication errors
1. Use Personal Access Token instead of password
2. Or set up SSH keys: https://docs.github.com/en/authentication/connecting-to-github-with-ssh

### If you need to update later
```bash
git add .
git commit -m "Your commit message"
git push
```

## After Pushing

1. ✅ Your code is now on GitHub!
2. ✅ You can share the repository URL
3. ✅ You can deploy from GitHub to Vercel/Netlify
4. ✅ Others can clone and contribute
5. ✅ Your deployment workflows will work

## Next Steps After Pushing

1. **Deploy from GitHub**: Connect your GitHub repo to Vercel/Netlify for automatic deployments
2. **Add CI/CD**: The GitHub Actions workflow (`.github/workflows/deploy-frontend.yml`) will work automatically
3. **Collaborate**: Share the repository with team members
4. **Create Releases**: Tag versions for production releases
