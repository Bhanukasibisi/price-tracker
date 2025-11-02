# 🚀 Quick Deployment Guide

## Option 1: Netlify Drag & Drop (Fastest - No CLI needed)

1. **Go to [netlify.com](https://netlify.com)**
2. **Sign up/Login**
3. **Drag the `frontend/build` folder** to the Netlify deploy area
4. **Get your URL instantly!** (e.g., `https://random-name-123.netlify.app`)

This URL can be used immediately for Amazon Associates registration!

## Option 2: Vercel via Web Dashboard

1. **Go to [vercel.com](https://vercel.com)**
2. **Sign up with GitHub**
3. **Click "New Project"**
4. **Import your Git repository** or connect GitHub
5. **Configure:**
   - Root Directory: `frontend`
   - Build Command: `npm run build`
   - Output Directory: `build`
6. **Click Deploy**
7. **Get your URL!**

## Option 3: Vercel CLI (If you want to use terminal)

First, login to Vercel in your terminal:
```bash
cd frontend
vercel login
vercel --prod
```

Then follow the prompts.

## Option 4: GitHub Pages (Free, but slower)

1. Push your code to GitHub
2. Go to repository Settings > Pages
3. Select source: GitHub Actions
4. The workflow file I created (`.github/workflows/deploy-frontend.yml`) will deploy automatically

## Recommended: Netlify Drag & Drop

This is the fastest way to get a live URL right now:

1. Open [netlify.com](https://netlify.com)
2. Drag `frontend/build` folder
3. Done! You'll have a URL immediately.

## After Deployment

1. **Note your deployment URL** (you'll need it for Amazon Associates)
2. **Update frontend API URL** when backend is deployed:
   - In Vercel/Netlify: Add environment variable `REACT_APP_API_URL` with your backend URL
   - Redeploy frontend
3. **Register for Amazon Associates** using your new URL

## Next Steps

1. Deploy frontend (get URL) ✅
2. Register for Amazon Associates (using the URL)
3. Get API keys
4. Deploy backend
5. Configure environment variables
6. Test complete application
