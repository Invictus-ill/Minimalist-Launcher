# Minimal Launcher 🚀

A clean, gesture-friendly Android launcher focused on simplicity and functionality.

## Current Release: MVP 0.1.0 "Foundation"

[![Release](https://img.shields.io/badge/release-v0.1.0-blue.svg)](https://github.com/Invictus-ill/Minimalist-Launcher/tree/release/mvp-0.1.0)
[![Android](https://img.shields.io/badge/platform-Android-green.svg)](https://android.com)
[![License](https://img.shields.io/badge/license-MIT-orange.svg)](LICENSE)

## ✨ Features

### 🎯 Core Functionality
- **Clean App Listing**: Minimal interface showing all installed apps
- **Smart Folders**: Create and organize apps into custom folders
- **Real-time Search**: Instant app filtering with beautiful animations
- **Icon Toggle**: Switch between icon view and text-only mode

### 🎮 Floating Action Interface
- **🔍 Search FAB**: Dedicated search with animated slide-up bar
- **📷 Camera Button**: Quick camera access (customizable in future)
- **⚙️ Action Menu**: Expandable menu for folder creation and settings
- **🎨 Material Design**: Color-coded actions with smooth animations

## 🏗️ Architecture

### Current Implementation (`main` branch)
- **Floating Action Buttons**: Material Design FABs for all actions
- **Animated Search**: Beautiful slide-up search bar
- **Expandable Menu**: Rotating main FAB with secondary actions

### Experimental Branches
We're actively experimenting with different UI approaches:

- **`feature/quick-fix-padding`**: Quick visibility fix with padding
- **`feature/gesture-based-ui`**: Full gesture-based interface
- **`feature/auto-hide-bar`**: Minimal auto-hiding bottom bar  
- **`feature/hybrid-approach`**: Best of all approaches combined

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or newer
- Android SDK 33
- Device running Android 5.0+ (API 21)

### Installation
1. **Clone the repository**
   ```bash
   git clone https://github.com/Invictus-ill/Minimalist-Launcher.git
   cd Minimalist-Launcher
   ```

2. **Open in Android Studio**
   - Import the project
   - Let Gradle sync

3. **Build and Run**
   - Connect your Android device or start an emulator
   - Click Run or use `Ctrl+R`

4. **Set as Default Launcher** (Optional)
   - Press Home button after installation
   - Select "Minimal Launcher" 
   - Choose "Always" to set as default

## 🎨 Screenshots

*Coming soon - screenshots of the beautiful minimal interface*

## 🔮 Roadmap

### Near Term (v0.2.0)
- [ ] Solve FAB screen coverage issue
- [ ] Implement chosen UI approach from experiments
- [ ] Add app usage statistics
- [ ] Improve folder management UX

### Medium Term (v0.3.0)
- [ ] Customizable camera/action button
- [ ] Gesture shortcuts
- [ ] Theme system
- [ ] Widget support

### Long Term (v1.0.0)
- [ ] Full gesture navigation
- [ ] Smart app suggestions
- [ ] Backup/restore settings
- [ ] Accessibility improvements

## 🤝 Contributing

We welcome contributions! Here's how you can help:

1. **🐛 Report Bugs**: Open an issue with detailed reproduction steps
2. **💡 Suggest Features**: Share your ideas for improving the launcher
3. **🔧 Code Contributions**: Fork, create a feature branch, and submit a PR
4. **📱 Testing**: Try different UI approaches and provide feedback

### Development Workflow
```bash
# Experiment with different UI approaches
git checkout feature/gesture-based-ui    # Try gesture-only interface
git checkout feature/auto-hide-bar       # Try auto-hiding bottom bar
git checkout feature/hybrid-approach     # Try combined approach

# Create new experiments
git checkout -b feature/my-idea main
```

## 📋 Known Issues

- **Screen Coverage**: Current FABs cover bottom portion of app list
- **Discoverability**: Some gestures may not be immediately obvious
- **Customization**: Limited personalization options (planned for future)

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Material Design**: For beautiful design components
- **Android Team**: For excellent development tools
- **Community**: For feedback and feature suggestions

---

**Made with ❤️ for Android users who love minimal, functional interfaces**

*Want to contribute? Check out our [experimental branches](BRANCHING_STRATEGY.md) and help us find the perfect UI approach!*