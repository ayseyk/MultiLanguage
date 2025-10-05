# Language App

This project is a sample Android application demonstrating multi-language support and right-to-left (RTL) layout features.

## Features

- 🇹🇷 **Turkish** support (default language)
- 🇬🇧 **English** support
- 🇸🇦 **Arabic** support
- 🔄 **Right-to-left (RTL)** layout support
- 🎨 Modern UI with **Jetpack Compose**
- 🌐 **Dynamic language switching** feature

## Supported Languages

| Language | Code | RTL Support |
|----------|------|-------------|
| Turkish | `tr` | ❌ |
| English | `en` | ❌ |
| Arabic | `ar` | ✅ |

## Technical Details

### Technologies Used
- **Jetpack Compose** - Modern Android UI toolkit
- **Material Design 3** - UI components
- **AppCompatDelegate** - Language switching API
- **LocalLayoutDirection** - RTL layout support

### Project Structure
```
app/src/main/
├── java/com/sirius/language/
│   ├── MainActivity.kt              # Main activity
│   ├── ChangeLanguageScreen.kt      # Language switching screen
│   ├── AppConstant.kt               # Language codes
│   └── ui/theme/                    # Theme files
└── res/
    ├── values/                      # Turkish (default)
    ├── values-en/                   # English
    ├── values-ar/                   # Arabic
    └── drawable/                    # Language flags
```

### Language Switching Logic
The app cycles through three languages:
1. Turkish → English
2. English → Arabic
3. Arabic → Turkish

### RTL Support
- `supportsRtl="true"` setting in `AndroidManifest.xml`
- Dynamic changes with `configChanges="locale|layoutDirection"`
- Using `LocalLayoutDirection` in Compose
- RTL layout with `Arrangement.End`

## Installation

1. Clone the project
2. Open in Android Studio
3. Complete Gradle sync
4. Run the application

## Usage

1. Open the application
2. Click the language change button
3. Switch between supported languages
4. RTL layout automatically activates when Arabic is selected

## Development

### Adding New Language
1. Create `values-[language-code]/strings.xml` file
2. Add language code to `AppConstant.kt`
3. Update language logic in `ChangeLanguageScreen.kt`
4. Add language flag icon

### Adding RTL Support
1. Check `supportsRtl="true"` setting in manifest
2. Use `LocalLayoutDirection` in Compose
3. Adjust `Arrangement` values for RTL

