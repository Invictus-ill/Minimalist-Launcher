# Minimal Launcher - Release Notes

## MVP 0.1.0 - "Foundation" 🏗️
**Release Date**: August 16, 2025
**Branch**: `release/mvp-0.1.0`

### 🎯 What's New
This is our first functional release of the Minimal Launcher - a clean, gesture-friendly Android launcher focused on simplicity and functionality.

### ✨ Features Implemented

#### Core Launcher Functionality
- **App Listing**: Clean list view of all installed applications
- **Folder Management**: Create and organize apps into custom folders
- **App Context Menu**: Long-press for app actions (open, info, uninstall, folder management)

#### Floating Action Interface
- **Search Functionality**: 
  - Dedicated search FAB with real-time filtering
  - Beautiful animated search bar with slide-up animation
  - Auto-hide functionality during navigation
- **Expandable Menu**: 
  - Main FAB with rotating animation
  - Create Folder action (green FAB)
  - Hide/Show Icons toggle (orange FAB)
- **Camera/Action Button**: 
  - Quick camera access (bottom-left)
  - Future-ready for customization (Apple Action Button style)

#### Visual Design
- **Material Design**: Modern FAB components with proper elevation
- **Color-coded Actions**: Each function has distinct colors for quick recognition
- **Smooth Animations**: 
  - FAB menu expansion/collapse with staggered timing
  - Search bar slide animations
  - Icon toggle animations
- **Clean Typography**: Centered app title, readable app names

#### Technical Foundation
- **Folder System**: Persistent folder management with SharedPreferences
- **Icon Management**: Toggle between showing/hiding app icons
- **Navigation**: Smart back button handling and folder navigation
- **Performance**: Efficient RecyclerView with proper view recycling

### 🎨 Design Philosophy
- **Minimal Interface**: Clean design with essential functions easily accessible
- **Gesture-Ready**: Foundation laid for future gesture-based interactions
- **Customizable**: Camera button ready for user customization
- **Material Design**: Follows Android design guidelines

### 🔧 Technical Details
- **Target SDK**: Android 33
- **Min SDK**: Android 21 (covers 95%+ of devices)
- **Architecture**: Single Activity with RecyclerView
- **Storage**: SharedPreferences for folder management
- **Dependencies**: AndroidX, Material Components

### 🐛 Known Issues
- **Screen Coverage**: FABs cover bottom portion of app list (addressed in upcoming releases)
- **Discovery**: Some functions may not be immediately discoverable
- **Customization**: Camera button currently only opens camera

### 🚀 What's Next
After this stable release, we'll be experimenting with different UI approaches:
- **Quick Fix**: Padding adjustments for better content visibility
- **Gesture-Based**: Replace FABs with gestures for maximum screen space
- **Auto-Hide Bar**: Minimal bottom bar that disappears when not needed
- **Hybrid Approach**: Best combination of gestures and minimal UI

### 📱 Installation
1. Clone the repository
2. Open in Android Studio
3. Build and install on device
4. Enjoy your minimal launcher experience!

---

**Committed by**: Claude Code Assistant
**Repository**: https://github.com/Invictus-ill/Minimalist-Launcher