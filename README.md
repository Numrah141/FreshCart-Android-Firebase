# FreshCart - Modern Grocery Shopping App

FreshCart is a feature-rich Android application designed to provide a seamless grocery shopping experience. It leverages **Firebase Realtime Database** for instant data synchronization and **Firebase Authentication** for secure user management.

## 🚀 Features

- **User Authentication**: Secure Login and Registration using Firebase Auth (Email/Password & Google Sign-In).
- **Dynamic Home Screen**: Features a promotional banner and categorized product browsing.
- **Product Discovery**: Browse products by categories (Fruits, Vegetables, Dairy, etc.) with real-time updates.
- **Detailed Product View**: View product descriptions, ratings, and price details.
- **Smart Shopping Cart**: 
  - Add/Remove items with a single click.
  - Real-time stock and price calculation.
  - Persistent cart storage in the cloud.
- **Order Management**: Complete checkout workflow with order history tracking.
- **Modern UI**: Built using Material Design, Responsive Layouts, and smooth transitions.

## 🛠 Tech Stack

- **Language**: Java
- **Backend**: Firebase Realtime Database (NoSQL)
- **Security**: Firebase Authentication
- **Image Loading**: Glide
- **UI Components**: RecyclerViews, Fragments, Navigation Component, CardViews.

## 📁 Project Structure

- `ui/`: Contains Fragments for Home, Cart, Profile, and Orders.
- `adapters/`: Custom adapters for efficiently displaying lists of categories, products, and cart items.
- `models/`: Data models for Users, Products, Categories, and Orders.
- `DetailedActivity.java`: Handles product detail display and cart logic.
- `RegistrationActivity.java` & `LoginActivity.java`: Manage the authentication flow.

## ⚙️ Setup Instructions

1. **Clone the project**:
   ```bash
   git clone https://github.com/YOUR_USERNAME/FreshCart-Android-Firebase.git
   ```
2. **Setup Firebase**:
   - Create a new project in [Firebase Console](https://console.firebase.google.com/).
   - Add an Android App with your package name: `com.example.groceryapp_project`.
   - Download `google-services.json` and place it in the `app/` directory.
   - Enable **Email/Password** and **Google** sign-in in the Firebase Auth section.
3. **Database Import**:
   - Import the provided `firebase_database.json` into your Firebase Realtime Database.
4. **Build & Run**: Use Android Studio to build and run the app on an emulator or physical device.

## 📸 Screenshots

*(You can add your screenshots here to make the README look even better!)*

---

Developed for high-performance mobile commerce demonstration.
