# 🏦 Loan Calculator - Android App# Android Loan Calculator App



A professional **Android Loan Calculator** app with elegant Material Design UI for calculating EMI, total amount, and interest for various types of loans.A comprehensive Android application for calculating loan EMI (Equated Monthly Installment), total amount payable, and total interest based on various loan parameters.



![Android](https://img.shields.io/badge/Platform-Android-green.svg)## Features

![API](https://img.shields.io/badge/API-21%2B-brightgreen.svg)

![License](https://img.shields.io/badge/License-MIT-blue.svg)### 🏦 Loan Calculation

- **EMI Calculation**: Calculate monthly installment based on principal, interest rate, and tenure

## 📱 Features- **Total Amount**: Calculate total amount payable over the loan tenure

- **Total Interest**: Calculate total interest payable on the loan

### 💰 **Loan Calculations**- **Smart Interest Rates**: Auto-suggest interest rates based on loan type, profile, and CIBIL score

- **EMI Calculator** - Monthly installment calculation

- **Total Amount** - Complete payable amount over tenure### 📱 User Interface

- **Total Interest** - Interest component calculation- **Material Design**: Modern Material Design 3 components

- **Multiple Loan Types** - Home, Personal, Car, Education, Business loans- **Responsive Layout**: Optimized for different screen sizes

- **Profile-based Rates** - Salaried, Self-employed, Professional, Business- **Input Validation**: Comprehensive validation with error messages

- **Real-time Results**: Instant calculation display with smooth animations

### 🎨 **Modern UI/UX**

- **Material Design 3** - Latest design principles### 🎯 Loan Categories

- **Elegant Cards** - Clean, professional appearance- **Home Loan**: Residential property financing

- **Color-coded Results** - Easy-to-understand visual feedback- **Personal Loan**: Unsecured personal financing

- **Real Estate Branding** - Professional logo integration- **Car Loan**: Vehicle financing

- **Responsive Design** - Works on all screen sizes- **Education Loan**: Educational expenses

- **Business Loan**: Commercial financing

### 🔧 **Smart Features**

- **Auto Interest Rate** - Suggests rates based on loan profile### 👤 Profile Types

- **Input Validation** - Comprehensive error checking- **Salaried**: Regular salaried employees

- **CIBIL Score Integration** - Credit score consideration- **Self Employed**: Self-employed individuals

- **Currency Formatting** - Indian Rupee formatting- **Professional**: Professional service providers

- **Professional Results** - Bank-grade calculation accuracy- **Business**: Business owners



## 🚀 Getting Started## Screenshots



### Prerequisites*Note: Screenshots will be added once the app is built and tested.*

- **Android Studio** Arctic Fox or later

- **Java JDK 17** or later## Technical Specifications

- **Android SDK API 21+**

- **Gradle 8.0+**### Development Environment

- **Language**: Java

### Installation- **Min SDK**: API 21 (Android 5.0)

- **Target SDK**: API 34 (Android 14)

1. **Clone the repository**- **Compile SDK**: API 34

   ```bash

   git clone https://github.com/yourusername/loan-calculator-android.git### Dependencies

   cd loan-calculator-android- **AndroidX AppCompat**: 1.6.1

   ```- **Material Components**: 1.10.0

- **ConstraintLayout**: 2.1.4

2. **Open in Android Studio**- **AndroidX Core**: 1.12.0

   - File → Open → Select project folder

   - Wait for Gradle sync to complete### Architecture

- **Pattern**: MVC (Model-View-Controller)

3. **Build the project**- **Components**:

   ```bash  - `MainActivity.java`: Main UI controller

   ./gradlew assembleDebug  - `LoanCalculator.java`: Core calculation logic

   ```  - `activity_main.xml`: UI layout with Material Design



4. **Install on device/emulator**## Installation & Setup

   ```bash

   ./gradlew installDebug### Prerequisites

   ```- Android Studio Arctic Fox or later

- Android SDK API 21+

## 🏗️ Project Structure- Java 8+



```### Steps to Build

📦 LoanCalculator/1. **Clone/Download** the project to your local machine

├── 📁 app/2. **Open** the project in Android Studio

│   ├── 📁 src/main/3. **Sync** the project with Gradle files

│   │   ├── 📁 java/com/example/loancalculator/4. **Build** the project using Build → Make Project

│   │   │   ├── MainActivity.java         # Main UI controller5. **Run** the app on an emulator or physical device

│   │   │   └── LoanCalculator.java       # Core calculation logic

│   │   ├── 📁 res/### Running the App

│   │   │   ├── 📁 layout/1. Connect an Android device or start an emulator

│   │   │   │   └── activity_main.xml     # Main UI layout2. Click the **Run** button in Android Studio

│   │   │   ├── 📁 values/3. Select your target device

│   │   │   │   ├── colors.xml            # App color scheme4. The app will install and launch automatically

│   │   │   │   ├── strings.xml           # String resources

│   │   │   │   └── styles.xml            # App themes## Usage Guide

│   │   │   ├── 📁 drawable/

│   │   │   │   └── logo_real_estate.png  # App logo### Basic Calculation

│   │   │   └── 📁 mipmap-*/1. **Enter Loan Amount**: Input the principal amount you want to borrow

│   │   │       └── ic_launcher.png       # App icon2. **Select Loan Type**: Choose from Home Loan, Personal Loan, etc.

│   │   └── AndroidManifest.xml3. **Select Profile**: Choose your employment type (Salaried, Self Employed, etc.)

│   └── build.gradle                      # App dependencies4. **Enter CIBIL Score**: Input your credit score (optional for auto-rate suggestion)

├── build.gradle                          # Project build script5. **Enter Interest Rate**: Manual input or use auto-suggested rate

├── settings.gradle                       # Project settings6. **Enter Loan Tenure**: Loan duration in months

└── 📁 .vscode/                          # VS Code configuration7. **Calculate**: Tap the "Calculate EMI" button to see results

```

### Understanding Results

## 💻 Development- **Monthly EMI**: Amount to be paid each month

- **Total Amount**: Total amount payable over the entire tenure

### Building in VS Code- **Total Interest**: Total interest component in the loan

This project is configured to build in **Visual Studio Code** with Android development support:

## Calculation Formula

1. **Install Extensions**

   - Android debugging supportThe app uses the standard EMI calculation formula:

   - Java Extension Pack

   - Gradle for Java```

EMI = P × r × (1 + r)^n / ((1 + r)^n - 1)

2. **Build Commands**```

   ```bash

   # Build debug APKWhere:

   ./gradlew assembleDebug- **P** = Principal loan amount

   - **r** = Monthly interest rate (Annual rate ÷ 12 ÷ 100)

   # Clean project- **n** = Number of monthly installments

   ./gradlew clean

   ## Input Validation

   # Install on device

   ./gradlew installDebug### Loan Amount

   ```- Must be greater than ₹0

- Maximum limit: ₹1 Crore

3. **VS Code Tasks**- Only numeric values accepted

   - `Ctrl+Shift+P` → "Tasks: Run Task"

   - Select "Android: Build Debug APK"### Interest Rate

- Range: 0.1% to 50% per annum

### Key Technologies- Supports decimal values

- **Language**: Java- Auto-suggestion based on loan profile

- **UI Framework**: Material Design Components

- **Architecture**: MVC Pattern### Loan Tenure

- **Build System**: Gradle- Range: 1 to 360 months (30 years)

- **IDE Support**: Android Studio + VS Code- Integer values only

- Common tenures: 12, 24, 36, 60, 120, 240 months

## 🧮 Calculation Formula

### CIBIL Score

The app uses the standard **EMI calculation formula**:- Range: 300 to 900

- Used for auto-suggesting interest rates

```- Optional field

EMI = P × r × (1 + r)^n / ((1 + r)^n - 1)

```## Interest Rate Logic



Where:The app includes smart interest rate suggestions based on:

- **P** = Principal loan amount

- **r** = Monthly interest rate (Annual rate ÷ 12 ÷ 100)### Loan Categories

- **n** = Number of monthly installments- **Home Loan**: 8.5% - 11.45%

- **Personal Loan**: 10.5% - 24%

## 📊 Supported Loan Types- **Car Loan**: 7.5% - 15%

- **Education Loan**: 8% - 16%

| Loan Type | Interest Rate Range | Features |- **Business Loan**: 12% - 20%

|-----------|-------------------|----------|

| **Home Loan** | 8.5% - 11.45% | Property financing |### Profile-based Rates

| **Personal Loan** | 10.5% - 24% | Unsecured financing |- **Salaried**: Lower rates due to stable income

| **Car Loan** | 7.5% - 15% | Vehicle financing |- **Self Employed**: Slightly higher rates

| **Education Loan** | 8% - 16% | Educational expenses |- **Professional**: Competitive rates

| **Business Loan** | 12% - 20% | Commercial financing |- **Business**: Variable based on business type



## 🎨 Design System### CIBIL Score Impact

- **Above 785**: Best rates

### Color Palette- **700-785**: Standard rates

- **Primary Blue**: `#1565C0` - Trust & reliability- **Below 700**: Higher rates

- **Success Green**: `#28A745` - Positive results

- **Warning Yellow**: `#FFC107` - Important information## Error Handling

- **Background**: `#F8F9FA` - Clean & modern

### Input Validation Errors

### Typography- Empty field validation

- **Headers**: Bold, 22-28sp- Range validation for all numeric inputs

- **Body Text**: Regular, 16sp- Format validation for decimal inputs

- **Results**: Bold, 18sp

- **Font Family**: System default (Roboto)### Calculation Errors

- Division by zero protection

## 📱 Device Compatibility- Overflow handling for large calculations

- Rounding to 2 decimal places for currency

- **Minimum Android Version**: 5.0 (API 21)

- **Target Android Version**: 14 (API 36)### User Feedback

- **Device Coverage**: ~97% of active Android devices- Toast messages for errors

- **Screen Sizes**: All (phones & tablets)- Input field error highlights

- Clear error messaging

## 🔧 Configuration

## Testing

### Environment Variables

Set these for building:### Manual Testing Scenarios

```bash1. **Valid Inputs**: Test with standard loan values

JAVA_HOME=C:\Program Files\Microsoft\jdk-17.0.16.8-hotspot2. **Edge Cases**: Test with minimum and maximum values

ANDROID_HOME=C:\Users\[Username]\AppData\Local\Android\Sdk3. **Invalid Inputs**: Test error handling

```4. **UI Responsiveness**: Test on different screen sizes

5. **Auto-rate Feature**: Test interest rate suggestions

### Gradle Properties

Key configurations in `gradle.properties`:### Sample Test Cases

```properties```

android.useAndroidX=trueTest Case 1: Standard Home Loan

android.suppressUnsupportedCompileSdk=36- Amount: ₹50,00,000

org.gradle.jvmargs=-Xmx2048m- Rate: 8.5%

```- Tenure: 240 months

- Expected EMI: ₹43,391

## 🧪 Testing

Test Case 2: Personal Loan

### Manual Testing- Amount: ₹5,00,000

1. **Valid Inputs**: Standard loan calculations- Rate: 12%

2. **Edge Cases**: Minimum/maximum values- Tenure: 60 months

3. **Error Handling**: Invalid input validation- Expected EMI: ₹11,122

4. **UI Testing**: Different screen sizes```



### Sample Test Cases## Future Enhancements

```

Test Case 1: Home Loan### Planned Features

- Amount: ₹50,00,000- **Loan Comparison**: Compare multiple loan options

- Rate: 8.5%- **Amortization Schedule**: Detailed payment breakdown

- Tenure: 240 months- **Prepayment Calculator**: Calculate savings from prepayments

- Expected EMI: ₹43,391- **Tax Benefits**: Calculate tax savings for eligible loans

- **Loan Eligibility**: Check loan eligibility based on income

Test Case 2: Personal Loan

- Amount: ₹5,00,000### Technical Improvements

- Rate: 12%- **Database Integration**: Save calculation history

- Tenure: 60 months- **Cloud Sync**: Sync data across devices

- Expected EMI: ₹11,122- **Export Options**: PDF/Excel export of calculations

```- **Dark Theme**: Theme customization options

- **Multi-language**: Support for regional languages

## 📈 Future Enhancements

## Contributing

- [ ] **Loan Comparison** - Compare multiple loan options

- [ ] **Amortization Schedule** - Detailed payment breakdown### Development Guidelines

- [ ] **Prepayment Calculator** - Early payment benefits1. Follow Android development best practices

- [ ] **Tax Benefits Calculator** - Tax savings calculation2. Use Material Design components

- [ ] **Dark Theme** - Night mode support3. Implement proper input validation

- [ ] **Export Options** - PDF/Excel export4. Include unit tests for calculations

5. Follow clean code principles

## 🤝 Contributing

### Code Structure

1. **Fork** the repository```

2. **Create** a feature branch (`git checkout -b feature/AmazingFeature`)app/

3. **Commit** your changes (`git commit -m 'Add some AmazingFeature'`)├── src/main/java/com/example/loancalculator/

4. **Push** to the branch (`git push origin feature/AmazingFeature`)│   ├── MainActivity.java          # Main UI controller

5. **Open** a Pull Request│   └── LoanCalculator.java        # Calculation logic

├── src/main/res/

### Development Guidelines│   ├── layout/

- Follow Android development best practices│   │   └── activity_main.xml      # Main UI layout

- Use Material Design components│   ├── values/

- Include proper input validation│   │   ├── colors.xml             # Color definitions

- Write clean, documented code│   │   ├── strings.xml            # String resources

- Test on multiple devices│   │   └── styles.xml             # Theme definitions

│   └── drawable/                  # UI assets

## 📄 License└── build.gradle                   # App dependencies

```

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

## License

## 👨‍💻 Author

This project is created for educational and demonstration purposes. Feel free to use and modify as needed.

**Your Name**

- GitHub: [@yourusername](https://github.com/yourusername)## Support

- Email: your.email@example.com

For questions or issues:

## 🙏 Acknowledgments1. Check the troubleshooting section

2. Review the code comments

- **Material Design** by Google3. Test with sample inputs provided

- **Android Developer Documentation**

- **VS Code Android Development Extensions**## Version History

- **Open Source Community**

### v1.0.0 (Current)

---- Initial release

- Basic EMI calculation

**Built with ❤️ for Android developers and financial professionals**- Material Design UI

- Input validation

## 📞 Support- Auto-interest rate suggestions



For questions or issues:---

1. Check existing [Issues](https://github.com/yourusername/loan-calculator-android/issues)

2. Create a new issue with detailed description**Built with ❤️ using Android Studio and Material Design**
3. Provide device information and Android version

---

*Last updated: November 2024*