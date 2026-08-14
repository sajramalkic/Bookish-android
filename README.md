# Bookish

Bookish is an Android application for discovering books and viewing essential information about them in a simple mobile interface. Users can search for books, browse the results through a visual grid and open a dedicated details screen for additional information.

The application was developed incrementally through laboratory exercises as part of the **Mobile Application Development** course at the Faculty of Electrical Engineering, University of Sarajevo.

## Features

* Search for books by title
* Retrieve book information from the Google Books API
* Display search results in a two-column grid
* Load book covers from remote image URLs
* Use a fallback image when a cover is unavailable
* Open a dedicated details screen for each book
* View authors, publisher, categories and book description
* Open the external information page for a selected book
* Share book information through the Android sharing interface

## How the application works

The home screen allows the user to enter a book title and start a search. Matching results are retrieved from the Google Books service and displayed as book cards containing the cover and basic information.

Selecting a book opens its details screen, where the user can view a longer description, authors, publisher, categories and a link to additional information. Book details can also be shared through other applications installed on the device.

## Architecture

Bookish separates data handling, navigation and user interface responsibilities into dedicated packages.

| Package         | Responsibility                                                    |
| --------------- | ----------------------------------------------------------------- |
| `model`         | Book data model used throughout the application                   |
| `data`          | Book data sources and communication with the Google Books service |
| `ui/components` | Reusable Compose components such as book cards                    |
| `ui/screens`    | Home and book details screens                                     |
| `navigation`    | Navigation between the book list and details screen               |
| `ui/theme`      | Application colours, typography and Material theme                |

This structure keeps the user interface independent from data retrieval and makes the application easier to extend and maintain.

## Technology

* Kotlin
* Jetpack Compose
* Material 3
* Navigation Compose
* Kotlin Coroutines
* Google Books API
* Coil for image loading
* Android sharing intents

## Running the project

### Requirements

* Android Studio
* Android SDK supported by the project configuration
* Internet connection for retrieving book data
* Google Books API access, if required by the current project configuration

### Setup

1. Clone the repository:

```bash
git clone https://github.com/sajramalkic/bookish-android.git
```

2. Open the project in Android Studio.
3. Allow Gradle to synchronize the project and download its dependencies.
4. Configure the Google Books API key if the project requires one.
5. Select an emulator or a connected Android device.
6. Run the application.

API keys and other sensitive configuration values should be stored locally and must not be committed to the repository.

## Author

Developed by Sajra Malkić.
