#!/bin/bash

echo "🚀 Starting Price Tracker Application..."
echo ""

# Check if backend JAR exists
if [ ! -f "backend/target/*.jar" ]; then
    echo "⚠️  Backend not built. Running build first..."
    ./build.sh
fi

# Start backend in background
echo "🔧 Starting Backend..."
cd backend
mvn spring-boot:run > ../backend.log 2>&1 &
BACKEND_PID=$!
echo "Backend PID: $BACKEND_PID"
cd ..

# Wait for backend to start
echo "⏳ Waiting for backend to start..."
sleep 10

# Check if backend is running
if ps -p $BACKEND_PID > /dev/null; then
   echo "✅ Backend is running on http://localhost:8080"
else
   echo "❌ Backend failed to start. Check backend.log for details"
   exit 1
fi

# Start frontend
echo "🔧 Starting Frontend..."
cd frontend
npm start

# Cleanup on exit
trap "echo 'Stopping services...'; kill $BACKEND_PID; exit" INT TERM
