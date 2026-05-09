=========================================
      FRESHBASKET GROCERY DELIVERY APP
=========================================

1. PROJECT OVERVIEW
-----------------------------------------
FreshBasket is a fully functional, premium-designed grocery delivery Android application. It provides users with a seamless shopping experience—from browsing categorized grocery items to managing a local shopping cart and viewing past orders.

The app uses modern Android development practices, emphasizing a clean MVVM architecture, robust local database caching with Room, and asynchronous network calls using Kotlin Coroutines and Retrofit.

2. KEY FEATURES
-----------------------------------------
* Animated Splash Screen: A modern 4-second loading screen with a custom hero illustration.
* Persistent Authentication: Phone/OTP based login simulation. The app remembers active sessions using SharedPreferences to bypass the login screen on subsequent app launches. 
  (Note: Use "1234" as the OTP to log in).
* Dynamic Home Dashboard: Features a time-sensitive greeting (Morning/Afternoon/Evening), a promotional banner, and scrollable product lists.
* Category Filtering: Horizontal list to filter products. Selected categories display visual color feedback.
* Cart Management: Add, increment, decrement, and remove items dynamically. Powered by a local Room database to persist cart states.
* Seamless Checkout: Simulated checkout process that calculates bill totals and saves the generated order to a local database.
* User Profile & Settings: Dedicated account section to view "My Addresses", "Payment Methods", and full "Order History".
* Full Dark Mode Support: Fully integrated DayNight themes overriding colors gracefully for low-light environments.

3. TECH STACK & LIBRARIES
-----------------------------------------
* Language: Kotlin
* UI Framework: XML Layouts (Material Design 3 Components)
* Architecture: MVVM (Model-View-ViewModel) + Repository Pattern
* Local Database: Room Database (KSP) for Cart and Order History
* Networking: Retrofit & OkHttp3 (using DummyJSON API)
* Image Loading: Glide (with caching optimizations)
* Asynchronous Programming: Kotlin Coroutines & Lifecycle Scopes
* Build System: Gradle Kotlin DSL (build.gradle.kts)
* Version Catalog: libs.versions.toml for dependency management

4. SYSTEM REQUIREMENTS
-----------------------------------------
* Minimum SDK: API 26 (Android 8.0 Oreo)
* Target/Compile SDK: API 34 (Android 14)
* IDE: Android Studio Iguana (or newer recommended)
* Gradle Plugin: 8.3+

5. HOW TO RUN THE PROJECT
-----------------------------------------
1. Extract or clone the project repository to your local machine.
2. Open Android Studio.
3. Select "Open" and navigate to the root directory of this project (`GroceryDeliveryApp`).
4. Wait for Gradle to finish syncing the dependencies. (Ensure you have an active internet connection).
5. Set up an Android Virtual Device (AVD) running API 26 or higher, or connect a physical Android device via USB debugging.
6. Click the green "Run" button (Shift + F10) in the toolbar.
7. Wait for the build process to finish and the app to launch on your device.

6. API USAGE
-----------------------------------------
This application uses the open-source DummyJSON API to fetch product data.
* Endpoint used: https://dummyjson.com/products/category/groceries
* No API key is required to run the application.

7. DEVELOPER NOTES
-----------------------------------------
* Authentication Simulation: The OTP system is a local simulation. Any phone number format is accepted, but the OTP code must be "1234" to proceed.
* Dark Mode: The dark mode toggle uses `AppCompatDelegate` to dynamically switch the app's theme at runtime and saves the state in `SharedPreferences`.

=========================================
              END OF README
=========================================
