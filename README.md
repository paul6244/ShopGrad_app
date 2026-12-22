# ShopGrad - Android Application

ShopGrad is a modern e-commerce mobile application built for Android using Kotlin and Jetpack Compose with Material Design 3.

## Features

- **Home & Product Catalog**: Browse featured products, filter by categories, search items in real-time, view pricing (with discount badges), ratings, and quick add-to-cart.
- **Categories Showcase**: Explore collections (Electronics, Fashion, Home, Fitness, Beauty, Books) with product counts and descriptions.
- **Shopping Cart Drawer**: Real-time cart state with quantity steppers (+/-), subtotal, shipping, 12% VAT calculations, and checkout routing.
- **Product Details Modal**: Full-screen product view with hero image, detailed specifications, stock status, ratings/reviews, and instant "Buy Now" flow.
- **3-Step Checkout Wizard**:
  1. *Shipping*: Full Name, Address, Region, Digital Address/Zip, and Ghana Phone number (+233).
  2. *Payment*: Mobile Money (MTN, Telecel, AT) & Paystack Card gateway simulation with animated payment verification.
  3. *Confirmation*: Order reference ID (`ORD-YYYYMMDD-...`), delivery estimate (3-5 business days), and shipping breakdown.
- **Order History & Tracking**: View past orders, filter by status (*Processing*, *Shipped*, *Delivered*, *Cancelled*), expandable order items, and reorder capability.
- **Favorites & Wishlist**: Toggle favorites from any card or detail sheet, batch "Add All to Cart", and quick clear.
- **User Profile & Settings**: Account profile, dark mode / light theme switcher, push notifications, email promotions, password updates, two-factor authentication (2FA), and JSON personal data export.
- **Authentication**: Sign in via Email/Password or Phone SMS OTP, user registration, and password recovery.

## Tech Stack & Architecture

- **Language**: Kotlin 2.1.0
- **UI Framework**: Jetpack Compose (Material Design 3)
- **Architecture**: MVVM with unidirectional data flow (`ShopViewModel`, `StateFlow`)
- **Async & Reactive**: Kotlin Coroutines & Flow
- **Image Loading**: Coil Compose (`AsyncImage`)
- **Build System**: Gradle Kotlin DSL (`build.gradle.kts`) with Version Catalog (`gradle/libs.versions.toml`)
- **Design System**: Material 3 Dynamic Color Scheme with Rose-500 (`#F43F5E`) & Purple-500 (`#A855F7`) accents
- **App Icon**: Custom adaptive launcher icon (`ic_launcher.xml` / `ic_launcher_round.xml`) with mipmap densities (mdpi to xxxhdpi)

## Project Structure

```
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/shopgrad/
│       │   ├── MainActivity.kt
│       │   ├── model/
│       │   │   ├── Models.kt
│       │   │   └── SampleData.kt
│       │   ├── ui/
│       │   │   ├── components/
│       │   │   │   ├── AppBottomBar.kt
│       │   │   │   ├── CartSheet.kt
│       │   │   │   ├── ProductCard.kt
│       │   │   │   └── ProductDetailSheet.kt
│       │   │   ├── screens/
│       │   │   │   ├── AuthScreens.kt
│       │   │   │   ├── CategoriesScreen.kt
│       │   │   │   ├── CheckoutScreen.kt
│       │   │   │   ├── FavoritesScreen.kt
│       │   │   │   ├── HomeScreen.kt
│       │   │   │   ├── OrdersScreen.kt
│       │   │   │   └── ProfileAndSettingsScreens.kt
│       │   │   └── theme/
│       │   │       ├── Color.kt
│       │   │       ├── Theme.kt
│       │   │       └── Type.kt
│       │   └── viewmodel/
│       │       └── ShopViewModel.kt
│       └── res/
│           ├── drawable/
│           ├── mipmap-*/
│           └── values/
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
└── metadata.json
```