VIT BFHL API - Quick Starter (Node + Vercel)

This zip contains a ready-to-deploy scaffold for the required POST /bfhl API.
Steps to use (very beginner-friendly):

1) Download and unzip this archive.
   - If you're on Windows: double-click the zip and click 'Extract'.
   - On macOS: double-click the zip.
   - On Linux: `unzip vit-bfhl-api.zip`

2) Open the folder in a code editor (Visual Studio Code recommended) or open a terminal in the folder.

3) Edit `api/bfhl.js` at the top: replace the placeholders with your details:
   - FULL_NAME: lowercase, underscores (e.g., sathwik_kumar)
   - DOB_DDMMYYYY: ddmmyyyy (e.g., 01012000)
   - EMAIL and ROLL: your email and roll number

4) Initialize Git and push to GitHub
   - Create a new repository on GitHub (follow prompts on github.com -> New repository).
   - Then in terminal run (replace the remote URL with your repo URL):
     git init
     git add .
     git commit -m "Initial commit - VIT BFHL API"
     git branch -M main
     git remote add origin https://github.com/<your-username>/vit-bfhl-api.git
     git push -u origin main

5) Deploy to Vercel (free)
   - Create an account at vercel.com (sign in with GitHub recommended).
   - Click 'New Project' -> Import Git Repository -> select your repo -> Deploy.
   - After deployment, your API endpoint will be:
     https://<your-vercel-app>.vercel.app/bfhl

6) Test the API (using curl or Postman)
   Example using curl (replace domain):
   curl -X POST "https://<your-vercel-app>.vercel.app/bfhl" -H "Content-Type: application/json" -d '{"data":["a","1","334","4","R","$"]}'

7) If you get errors:
   - Make sure you edited api/bfhl.js with your details.
   - Ensure your JSON payload uses straight quotes (not smart quotes).
   - If a platform-specific issue arises, copy the error and ask for help.

8) If you'd like, reply back here with your GitHub username and I can provide the exact git commands ready for you to paste (or give screenshots).

That's it — you now have a fully functional POST /bfhl scaffold ready to push & deploy!
