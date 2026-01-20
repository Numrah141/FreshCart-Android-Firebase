How to Get 
google-services.json
It looks like you already have a 
google-services.json
 file in your app folder, so you might not need to do this! However, if you need to regenerate it or are setting up a new project, here are the steps:

Go to Firebase Console:

Open console.firebase.google.com.
Select your project (or create a new one).
Add Android App:

Click the Android icon (or "Add app").
Package Name: Enter com.example.groceryapp_project (This MUST match exactly).
SHA-1 Certificate: Optional for now (but required later for Google Sign-In).
Click Register app.
Download Config File:

Click Download google-services.json.
Place File in Project:

Move the downloaded file into your project folder: groceryApp_project/app/.
Crucial: The file name must be exactly 
google-services.json
 (not google-services(1).json).
Enable Authentication:

In Firebase Console, go to Build > Authentication.
Click Get Started.
Sign-in method tab:
Enable Email/Password.
Enable Google. (You will need to add your SHA-1 fingerprint to Project Settings for this to work on a real device).
How to get SHA-1 (Required for Google Login)
Open Android Studio.
Open the Gradle tab (right side).
Navigate to groceryApp_project > app > Tasks > android > signingReport.
Double click signingReport.
Copy the SHA1 code from the console output.
Go to Firebase Console > Project Settings > General > Your Apps > Add fingerprint.