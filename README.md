# EverWeather - Android Weather Forecast App

A modern, offline-capable weather forecast application for Android built with Jetpack Compose, following clean architecture principles and Material Design 3 guidelines.

## 🌟 Features

### Core Features

- **Current Location Weather**: Automatically detects user location with graceful permission handling
- **5-Day Forecast**: Detailed weather predictions with hourly breakdowns
- **Offline Support**: View cached weather data without internet connection
- **Modern UI**: Samsung Weather-inspired design with smooth animations
- **Dark/Light Theme**: Full support for both themes with consistent branding

### Technical Features

- **MVVM Architecture**: Clean separation of concerns with ViewModels
- **Dependency Injection**: Hilt for managed dependencies
- **Local Database**: Room for offline data persistence
- **Networking**: Retrofit with OkHttp for API calls
- **Asynchronous Programming**: Kotlin Coroutines and Flow
- **Modern UI**: Jetpack Compose with Material Design 3

## 📱 Screenshots

### Home Screen

<!-- Add your screenshots here with proper captions -->

![Home Screen Light](screenshots/home_light.png)
_Home screen showing current weather and 5-day forecast in light mode_

![Home Screen Dark](screenshots/home_dark.png)
_Home screen in dark mode with weather metrics_

### Detail Screen

![Detail Screen](screenshots/detail.png)
_Detailed weather view for selected day_

![Hourly Forecast](screenshots/hourly.png)
_Hourly breakdown with temperature and precipitation_

### States

![Loading State](screenshots/loading.gif)
_Elegant loading state with progress indicator_

![Error State](screenshots/error.png)
_User-friendly error handling with retry option_

![Offline State](screenshots/offline.gif)
_Seamless offline experience with cached data_

## 🛠 Tech Stack

### Core Technologies

- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern declarative UI toolkit
- **Coroutines & Flow** - Asynchronous programming
- **Material Design 3** - Design system and components

### Architecture & DI

- **MVVM Architecture** - Model-View-ViewModel pattern
- **Hilt** - Dependency injection framework
- **Repository Pattern** - Data abstraction layer

### Data Layer

- **Room** - Local database for offline storage
- **Retrofit** - Type-safe HTTP client
- **OkHttp** - HTTP client with logging interceptor

### Additional Libraries

- **Coil** - Image loading (for weather icons)
- **Accompanist** - Jetpack Compose utilities

## 🏗 Architecture

```
app/
├── data/
│   ├── local/          # Room database and DAOs
│   ├── remote/         # Retrofit API services
│   ├── repository/     # Data repositories
│   └── model/          # Data models and entities
├── domain/
│   ├── repository/     # Repository interfaces
│   └── model/          # Domain models
├── ui/
│   ├── home/           # Home screen components
│   ├── detail/         # Detail screen components
│   ├── theme/          # App theming
│   └── navigation/     # Navigation setup
└── di/                 # Dependency injection modules
```

### Data Flow

1. **UI Layer**: Compose screens observing ViewModel state
2. **ViewModel**: Business logic and state management
3. **Repository**: Single source of truth for data
4. **Data Sources**: Room (local) and Retrofit (remote)
5. **Automatic Sync**: Cached data with background updates

## 🚀 Setup Instructions

### Prerequisites

- Android Studio Arctic Fox or later
- Android SDK 34+
- Java 11

### Installation

1. **Clone the repository**

   ```bash
   git clone https://github.com/eddgachi/everweather-kotlin-android-app
   ```

2. **Get API Key**

   - Sign up at [OpenWeatherMap](https://openweathermap.org/api)
   - Get your free API key

3. **Configure API Key**

   - Create `local.properties` in root directory
   - Add your API key:
     ```properties
     OPENWEATHER_API_KEY=your_api_key_here
     ```

4. **Build and Run**
   - Open project in Android Studio
   - Build the project (Ctrl+F9)
   - Run on device or emulator (Shift+F10)

### Build Configuration

The app uses Gradle with the following key configurations:

```kotlin
// local.properties
OPENWEATHER_API_KEY="your_actual_api_key"

// build.gradle.kts
buildConfigField("String", "OPENWEATHER_API_KEY", "\"${properties.getProperty("OPENWEATHER_API_KEY")}\"")
```

## 📊 API Integration

### OpenWeatherMap API

- **Endpoint**: `https://api.openweathermap.org/data/2.5/forecast`
- **Parameters**: Latitude, longitude, API key, units (metric), language
- **Response**: 5-day forecast with 3-hour intervals

### Example Request

```kotlin
@GET("data/2.5/forecast")
suspend fun getWeatherForecast(
    @Query("lat") lat: Double,
    @Query("lon") lon: Double,
    @Query("appid") apiKey: String,
    @Query("units") units: String = "metric",
    @Query("lang") lang: String = "en"
): WeatherApiResponse
```

## 🔧 Configuration

### Permissions

The app requires the following permissions:

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
<uses-permission android:name="android.permission.INTERNET" />
```

### Features

- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

## 🎨 UI/UX Design

### Design Principles

- **Clean & Modern**: Samsung Weather-inspired aesthetics
- **Intuitive**: Clear information hierarchy
- **Responsive**: Adapts to various screen sizes
- **Accessible**: Proper contrast and touch targets

### Components

- **Current Weather Card**: Large temperature display with conditions
- **Hourly Forecast**: Horizontal scrolling timeline
- **Daily Forecast**: 5-day overview with tap for details
- **Weather Metrics**: Grid layout for humidity, wind, etc.
- **Pull-to-Refresh**: Smooth data refresh gesture

## 🔄 Offline Strategy

### Data Synchronization

1. **Cache First**: Display local data immediately
2. **Background Update**: Fetch fresh data when online
3. **Smart Refresh**: Manual refresh updates both cache and UI
4. **Error Handling**: Graceful fallback to cached data

### Room Database Schema

```kotlin
@Database(
    entities = [CurrentWeather::class, ForecastItem::class],
    version = 1
)
abstract class WeatherDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao
}
```

## 🧪 Testing

### Test Coverage

- **Unit Tests**: ViewModels, repositories, use cases
- **Integration Tests**: Database and API interactions
- **UI Tests**: Compose testing for screens

### Running Tests

```bash
./gradlew test          # Run unit tests
./gradlew connectedTest # Run instrumentation tests
```

## 📈 Performance

### Optimization Techniques

- **Database Indexing**: Fast query performance
- **Network Caching**: Reduced API calls
- **Image Loading**: Efficient weather icon loading
- **State Management**: Minimal recompositions in Compose

## 🤝 Contributing

We welcome contributions! Please see our [Contributing Guidelines](CONTRIBUTING.md) for details.

### Development Workflow

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **OpenWeatherMap** for providing weather data API
- **Google** for Jetpack Compose and Android libraries
- **Material Design** for design system and components

## 📞 Support

If you encounter any issues or have questions:

1. Check [existing issues](https://github.com/eddgachi/everweather-kotlin-android-app/issues)
2. Create a [new issue](https://github.com/eddgachi/everweather-kotlin-android-app/issues/new)
3. Contact: your-email@example.com

## 🔗 Links

- [Source Code](https://github.com/eddgachi/everweather-kotlin-android-app)
- [API Documentation](https://openweathermap.org/api)
- [Releases](https://github.com/eddgachi/everweather-kotlin-android-app/releases)

---

**Built with ❤️ using Modern Android Development practices**
