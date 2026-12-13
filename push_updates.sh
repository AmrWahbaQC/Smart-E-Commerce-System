#!/bin/bash
cd "$(dirname "$0")"
echo "=== Pushing updates to GitHub ==="
read -p "What did you do?: " commit_msg

if [ -z "$commit_msg" ]; then
    commit_msg="Update game assets and code"
fi

git add .
git commit -m "$commit_msg"
git push origin main

echo "=== Pushing completed successfully! ==="
read -p "Press Enter..."
