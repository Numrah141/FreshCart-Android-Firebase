# Guide: How to Add Data to Firebase

Follow these steps to populate your Firebase Realtime Database with the initial grocery app data.

## 1. Locate the JSON file
I have placed a file named `firebase_initial_data.json` in the root of your project.
**Note:** I have updated this file to include **35 different products** using all the images available in your `drawable` folder!

## 2. Import to Firebase Console
1.  Open your [Firebase Console](https://console.firebase.google.com/).
2.  Go to **Realtime Database**.
3.  Click on the **Data** tab.
4.  Click the vertical three dots (ellipsis) on the top-right corner of the database data area.
5.  Select **Import JSON**.
6.  Click **Browse** and select the `firebase_initial_data.json` file.
7.  Click **Import**.

## 3. Verify in App
- Your **Home Screen** will now show a beautiful **Banner Image** at the top.
- You will see a long list of **35 products** across all categories.

---

### Is this project good for class display?
**YES, absolutely!** 
This project is excellent for a class presentation because:
1. **Real-Time Synergy**: It demonstrates how mobile apps sync data with a cloud backend (Firebase) instantly.
2. **Modern Architecture**: It uses Fragment-based navigation, Material Design components, and ViewBinding.
3. **Complete Workflow**: It covers the full cycle: User Auth -> Product Discovery -> Cart Management -> Order History.
4. **Rich Content**: With over 30 products and a professional banner, it looks like a "Real" production app.

