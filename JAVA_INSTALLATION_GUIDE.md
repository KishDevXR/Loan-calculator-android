# Java JDK Installation Guide for Android Development

## 🚀 **Recommended Method: Manual Installation**

### **Step 1: Download Java JDK**

1. **Go to Oracle Java Downloads**: https://www.oracle.com/java/technologies/downloads/#java11
   
   OR
   
   **Go to Adoptium (OpenJDK)**: https://adoptium.net/temurin/releases/?version=11

2. **Select your version**:
   - **For Android Development**: Java 11 or Java 17 (recommended)
   - **Your System**: Windows x64
   - **File Type**: .msi installer

3. **Download the installer** (example filename: `OpenJDK11U-jdk_x64_windows_hotspot_11.0.21_9.msi`)

### **Step 2: Install Java JDK**

1. **Run the downloaded .msi file**
2. **Follow the installation wizard**
3. **Note the installation path** (usually: `C:\Program Files\Eclipse Adoptium\jdk-11.0.x.x-hotspot\`)

### **Step 3: Set Environment Variables**

#### **Using GUI (Recommended for beginners):**

1. **Right-click "This PC"** → Properties
2. **Click "Advanced system settings"**
3. **Click "Environment Variables"**
4. **Under System Variables, click "New"**:
   - **Variable name**: `JAVA_HOME`
   - **Variable value**: `C:\Program Files\Eclipse Adoptium\jdk-11.0.x.x-hotspot`
5. **Find "Path" in System Variables** → Select → Edit
6. **Click "New"** and add: `%JAVA_HOME%\bin`
7. **Click OK** on all dialogs

#### **Using PowerShell (Advanced):**

```powershell
# Run PowerShell as Administrator
[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Eclipse Adoptium\jdk-11.0.x.x-hotspot", "Machine")
[Environment]::SetEnvironmentVariable("PATH", $env:PATH + ";%JAVA_HOME%\bin", "Machine")
```

### **Step 4: Verify Installation**

**Restart VS Code** and open a new terminal, then run:

```powershell
java -version
javac -version
echo $env:JAVA_HOME
```

You should see output like:
```
openjdk version "11.0.21" 2023-10-17
OpenJDK Runtime Environment Temurin-11.0.21+9
OpenJDK 64-Bit Server VM Temurin-11.0.21+9
```

---

## 🛠 **Alternative: Using Scoop Package Manager**

If you have Scoop installed:

```powershell
scoop bucket add java
scoop install openjdk11
```

---

## 📱 **Next Step: Android SDK**

After Java is installed, you'll need Android SDK. Two options:

### **Option 1: Android Studio (Easiest)**
- Download from: https://developer.android.com/studio
- Includes everything needed for Android development

### **Option 2: Command Line Tools Only**
- Download from: https://developer.android.com/studio#command-tools
- Smaller download, manual setup required

---

## 🔧 **Verification Commands**

Run these in VS Code terminal after installation:

```powershell
# Check Java
java -version
javac -version

# Check environment variables
echo $env:JAVA_HOME
echo $env:ANDROID_HOME

# Check if tools are in PATH
where java
where adb
```

---

## ⚠️ **Common Issues & Solutions**

### **"java is not recognized"**
- Restart VS Code and terminal
- Check PATH environment variable
- Verify JAVA_HOME is set correctly

### **Permission denied during installation**
- Run installer as Administrator
- Check Windows User Account Control settings

### **Multiple Java versions**
- Use `where java` to see which version is being used
- Update PATH to prioritize correct Java version

---

## 🎯 **Quick Setup Checklist**

- [ ] Download Java JDK 11 or 17
- [ ] Install using .msi installer
- [ ] Set JAVA_HOME environment variable
- [ ] Add Java to PATH
- [ ] Restart VS Code
- [ ] Verify with `java -version`
- [ ] Install Android SDK (next step)

Once Java is installed, come back to build your Android app! 🚀