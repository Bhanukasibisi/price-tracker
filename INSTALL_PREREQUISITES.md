# Install Prerequisites for Price Tracker

## 🚀 Quick Installation Guide

### Step 1: Install Homebrew (Package Manager)

Open Terminal and run:
```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

**Note**: You'll be prompted for your password. This is normal and safe.

### Step 2: Install Required Tools

After Homebrew is installed, run these commands:

```bash
# Install Java 17
brew install openjdk@17

# Install Node.js
brew install node

# Install PostgreSQL
brew install postgresql

# Start PostgreSQL service
brew services start postgresql
```

### Step 3: Verify Installation

```bash
# Check Java
java -version

# Check Node.js
node --version
npm --version

# Check PostgreSQL
psql --version
```

### Step 4: Build the Application

Once all tools are installed, run:

```bash
# Build everything
./build.sh

# Create database
createdb pricetracker

# Start the application
./start.sh
```

## 🔧 Alternative: Manual Installation

If you prefer not to use Homebrew:

### Java 17:
1. Go to https://adoptium.net/
2. Download "Temurin 17 (LTS)" for macOS
3. Install the .pkg file
4. Add to your shell profile:
   ```bash
   echo 'export PATH="/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home/bin:$PATH"' >> ~/.zshrc
   source ~/.zshrc
   ```

### Node.js:
1. Go to https://nodejs.org/
2. Download "LTS" version for macOS
3. Install the .pkg file

### PostgreSQL:
1. Go to https://postgresapp.com/
2. Download and install PostgreSQL.app
3. Start the app from Applications folder

## 🎯 After Installation

Once you have all tools installed, come back and I'll help you build and run the application!

## ❓ Need Help?

If you encounter any issues:
1. Make sure you have admin privileges (for Homebrew installation)
2. Check that your internet connection is stable
3. Try restarting Terminal after installations
4. Let me know what error messages you see

---

**Next Step**: After installing prerequisites, run `./build.sh` to build the application!
