#!/bin/bash

# Clean up and compile
rm -f *.class *.aot
javac PerformanceDemo.java

echo "🔍 Starting Project Leyden Benchmark (JDK 25)..."
echo "-----------------------------------------------"

# 1. Standard Run
echo "[Step 1] Measuring Standard Cold Start..."
STD_OUT=$(java PerformanceDemo)
STD_TIME=$(echo "$STD_OUT" | grep "Total OS-to-App Time" | awk '{print $5}' | sed 's/ms//')

# 2. Training Run
echo "[Step 2] Generating Leyden AOT Cache (Training)..."
java -Dtraining=true -XX:AOTCacheOutput=app.aot PerformanceDemo > /dev/null

# 3. Optimized Run
echo "[Step 3] Measuring Leyden Optimized Start..."
LEYDEN_OUT=$(java -XX:AOTCache=app.aot PerformanceDemo)
LEYDEN_TIME=$(echo "$LEYDEN_OUT" | grep "Total OS-to-App Time" | awk '{print $5}' | sed 's/ms//')

# 4. Results
DIFF=$((STD_TIME - LEYDEN_TIME))
PERCENT=$(awk "BEGIN {pc=($DIFF/$STD_TIME)*100; printf \"%.1f\", pc}")

echo "-----------------------------------------------"
echo "RESULT:"
echo "Baseline (Standard): $STD_TIME ms"
echo "Optimized (Leyden):   $LEYDEN_TIME ms"
echo ">>> PROJECT LEYDEN SAVED YOU $DIFF ms ($PERCENT% faster)"
echo "-----------------------------------------------"
