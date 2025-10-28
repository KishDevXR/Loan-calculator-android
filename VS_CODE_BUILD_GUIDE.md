# Building Android App in Visual Studio Code

## 🚀 **VS Code Setup Complete!**

Your Android Loan Calculator project is now configured to build in Visual Studio Code with the following features:

### **✅ Extensions Installed**
- Android debugging support
- Android iOS Emulator launcher  
- Java Extension Pack (already installed)
- Gradle for Java (already installed)

### **✅ VS Code Configuration Created**
- **Tasks**: Build, clean, install, and run Android app
- **Debug**: Launch configuration for Java debugging
- **Settings**: Android project settings and Java paths

---

## 📋 **Prerequisites to Install**

Before building, you need to install these tools:

### **1. Java Development Kit (JDK)**
```powershell
# Option 1: Using Chocolatey (recommended)
choco install openjdk11

# Option 2: Download manually from
# https://adoptopenjdk.net/ or https://www.oracle.com/java/technologies/downloads/
```

### **2. Android SDK & Command Line Tools**
```powershell
# Option 1: Install Android Studio (includes SDK)
# Download from: https://developer.android.com/studio

# Option 2: Command Line Tools only
# Download from: https://developer.android.com/studio#command-tools
```

### **3. Set Environment Variables**
Add these to your system environment variables:
```powershell
# JAVA_HOME (example path)
JAVA_HOME=C:\Program Files\Java\jdk-11.0.x

# ANDROID_HOME (example path)
ANDROID_HOME=C:\Users\YourUser\AppData\Local\Android\Sdk

# Add to PATH
PATH=%JAVA_HOME%\bin;%ANDROID_HOME%\tools;%ANDROID_HOME%\platform-tools;%PATH%
```

---

## 🔧 **Building in VS Code**

### **Method 1: Using VS Code Tasks (Recommended)**

1. **Open Command Palette**: `Ctrl+Shift+P`
2. **Type**: "Tasks: Run Task"
3. **Select** one of these tasks:
   - `Android: Build Debug APK` - Build the app
   - `Android: Clean Project` - Clean build files
   - `Android: Install Debug APK` - Install on device/emulator
   - `Android: Run on Device/Emulator` - Build, install & run

### **Method 2: Using Terminal**

Open VS Code terminal (`Ctrl+`` `) and run:

```powershell
# Build debug APK
.\gradlew.bat assembleDebug

# Clean project
.\gradlew.bat clean

# Install on connected device/emulator
.\gradlew.bat installDebug
```

### **Method 3: Using Build Shortcuts**

- **Build**: `Ctrl+Shift+P` → "Tasks: Run Build Task"
- **Debug**: `F5` (after building)

---

## 📱 **Running the App**

### **On Android Emulator**
1. **Start emulator** from Android Studio or VS Code command palette
2. **Run task**: "Android: Run on Device/Emulator"

### **On Physical Device**
1. **Enable Developer Options** on your Android device
2. **Enable USB Debugging**
3. **Connect via USB**
4. **Run task**: "Android: Run on Device/Emulator"

---

## 🛠 **VS Code Features Available**

### **IntelliSense & Code Completion**
- Java syntax highlighting
- Auto-completion for Android APIs
- Error detection and quick fixes

### **Debugging**
- Set breakpoints in Java code
- Step through code execution
- Variable inspection

### **Gradle Integration**
- Gradle task runner
- Dependency management
- Build output in terminal

### **Android Tools**
- ADB commands integration
- Emulator launcher
- APK installation

---

## 📂 **Project Structure in VS Code**

```
📦 LoanCalculator/
├── 📁 .vscode/
│   ├── tasks.json       # Build tasks
│   ├── launch.json      # Debug config
│   └── settings.json    # Project settings
├── 📁 app/
│   ├── 📁 src/main/java/com/example/loancalculator/
│   │   ├── MainActivity.java
│   │   └── LoanCalculator.java
│   ├── 📁 src/main/res/
│   └── build.gradle     # App dependencies
├── 📁 gradle/wrapper/   # Gradle wrapper
├── gradlew.bat         # Windows Gradle script
├── build.gradle        # Project build script
└── settings.gradle     # Project settings
```

---

## 🚦 **Quick Start Commands**

Once prerequisites are installed:

```powershell
# 1. Navigate to project
cd "d:\Andriod App\Test App"

# 2. Build the app
.\gradlew.bat assembleDebug

# 3. Check for connected devices
adb devices

# 4. Install on device (if connected)
.\gradlew.bat installDebug
```

---

## 🔍 **Troubleshooting**

### **Common Issues & Solutions**

1. **"java is not recognized"**
   - Install JDK and set JAVA_HOME
   - Add Java to PATH

2. **"adb is not recognized"**
   - Install Android SDK
   - Set ANDROID_HOME
   - Add platform-tools to PATH

3. **"No connected devices"**
   - Start Android emulator
   - Connect physical device with USB debugging

4. **Gradle build fails**
   - Run `.\gradlew.bat --refresh-dependencies`
   - Check internet connection
   - Verify Android SDK is installed

### **Verification Commands**
```powershell
# Check Java installation
java -version

# Check Android SDK
adb version

# Check connected devices
adb devices

# Check Gradle
.\gradlew.bat --version
```

---

## 🎯 **Next Steps**

1. **Install prerequisites** (JDK + Android SDK)
2. **Set environment variables**
3. **Restart VS Code**
4. **Run build task**: `Ctrl+Shift+P` → "Tasks: Run Task" → "Android: Build Debug APK"
5. **Test on emulator/device**

Your Android Loan Calculator is ready to build in VS Code! 🎉