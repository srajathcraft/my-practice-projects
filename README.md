# mvldev-assignment-7e-94-b1-94-1b-d6-4c-b7-Android-S-Rajath
Android Test
https://www.notion.so/mvlchain/MVL-Android-Test-Paper-30bd814b821b80f199defaa238c66405?source=copy_link


# MVL Dev Assignment

## Prerequisites

The project requires:

* Android Studio with Android Gradle Plugin `9.3.1` support
* JDK `17`
* Android SDK `37`
* Android device or emulator
* Internet connection
* Google Maps API key
* AQI API token
* Geocoding API key

The application is configured with:

* Android Studio Quail 3 | 2026.1.3 or compatible newer version
* `minSdk = 24`
* `targetSdk = 37`
* `compileSdk = 37`
* Java `17`
* Kotlin `2.4.10`

---

## Configuration

The application requires three API credentials to run correctly.

Create a `local.properties` file in the **root directory of the project** if it does not already exist.

Add the following:

```properties id="4l8h5r"
sdk.dir=<path-to-your-Android-SDK>

AQI_API_TOKEN=YOUR_AQI_API_TOKEN
MAPS_API_KEY=YOUR_GOOGLE_MAPS_API_KEY
GEOCODING_API_KEY=YOUR_GEOCODING_API_KEY
```

Replace the placeholder values with valid credentials.

### API credentials

**AQI API**

Used to retrieve AQI information for the location currently selected on the map.

```properties id="m5q6by"
AQI_API_TOKEN=YOUR_AQI_API_TOKEN
```

**Google Maps**

Used to display the map and map interactions.

```properties id="kby4hd"
MAPS_API_KEY=YOUR_GOOGLE_MAPS_API_KEY
```

The Google Maps API key must have the required Maps SDK for Android API enabled.

**Geocoding**

Used for location/geocoding information.

```properties id="q8f5bj"
GEOCODING_API_KEY=YOUR_GEOCODING_API_KEY
```

> API credentials are intentionally not included in the repository. They must be supplied locally by the reviewer.

---

## Run the Application

1. Clone the repository.
2. Open the project in Android Studio.
3. Make sure JDK 17 is configured.
4. Make sure Android SDK 37 is installed.
5. Add the required values to `local.properties`.
6. Allow Gradle sync to complete.
7. Connect an Android device or start an emulator.
8. Enable **Location Services** on the device/emulator.
9. Run the `app` configuration.

On first launch, grant the requested location permissions.

No backend server is required to run the application.

---

## Assignment Implementation

### Screen 1 — Location

* Displays Google Maps.
* Uses the device's current location for the initial map position.
* The center pin represents the location currently selected by the user.
* Moving the map updates the selected location.
* AQI is retrieved for the selected location.
* Location A and Location B can be saved.
* Users can add/edit nicknames for both locations.
* The map supports normal pan and zoom interactions.

### Booking

Once both Location A and Location B are available, the user can create a booking.

### Screen 4 — History

The assignment specifies:

GET /books?year=<currentYear>&month=<currentMonth>

Since no backend server is provided, this response is mocked locally as a `List<Book>`.

The request uses the **current year and current month**.

The History screen:

* Displays the total number of trips.
* Displays the total price of all trips.
* Calculates both values from the complete response.
* Displays all returned trips dynamically.
* Supports scrolling when the response contains many records.
* Does not use pagination.

The mock data contains multiple trips to allow the reviewer to verify scrolling and dynamic rendering.

---

## Architecture

The project follows an MVVM and layered architecture:

UI
 ↓
ViewModel
 ↓
Use Case
 ↓
Repository
 ↓
API / Mock / Device Data Source

Hilt is used for dependency injection.

UI state is exposed using `StateFlow`.

---

## Important

* `local.properties` is required for API configuration.
* Location Services must be enabled for current-location detection.
* Internet access is required for external API calls.
* The `/books` endpoint is mocked because no backend server is available.
* The application does not require a separate backend service to be started.
