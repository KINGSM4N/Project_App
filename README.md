# FoodTracker

FoodTracker is a mobile application that combines the core features of both nutrition and fitness apps into one convenient platform. It allows users to track their daily meals, monitor calorie intake, and follow personalized meal plans created with the help of certified nutritionists. At the same time, it offers access to workout guidance, fitness goal tracking, and expert consultation from fitness coaches. This integrated approach helps users build healthier habits by managing both diet and physical activity in a single, easy-to-use app.

## What the app does

The app starts with onboarding, sign up and a short survey where the user enters their personal data. After that the user lands on the home screen with recipes loaded from TheMealDB API. Any recipe can be opened to see its details, and the ones you like can be saved to favorites and sorted by name. The profile can be edited, and the notification settings are saved between launches. There is also a meal reminder that works in the background even when the app is closed.

## How it is built

The app is written in Kotlin with Jetpack Compose and follows the MVVM pattern. Data comes from the API through Retrofit and is shown with StateFlow, with loading, error (with a retry button) and empty states. Images are loaded with Coil. Favorites and the profile are stored in a Room database, and settings are stored with DataStore. Reminders are scheduled with WorkManager: when the Reminders switch is turned on, the setting is saved to DataStore, WorkManager schedules a worker, and the worker shows a notification. Turning the switch off cancels the work.

Tech stack: Kotlin, Jetpack Compose, MVVM, Retrofit, Coil, Room, DataStore, WorkManager, Coroutines, Navigation Compose.

## Screenshots

<table>
  <tr>
    <td><img src="screenshots/launch_page.png" width="200"/></td>
    <td><img src="screenshots/login_page.png" width="200"/></td>
    <td><img src="screenshots/sign_up_page.png" width="200"/></td>
    <td><img src="screenshots/survey.png" width="200"/></td>
  </tr>
  <tr>
    <td><img src="screenshots/home_page.png" width="200"/></td>
    <td><img src="screenshots/details_of_food.png" width="200"/></td>
    <td><img src="screenshots/favorites_page.png" width="200"/></td>
    <td><img src="screenshots/profile.png" width="200"/></td>
  </tr>
  <tr>
    <td><img src="screenshots/edit_profile.png" width="200"/></td>
    <td><img src="screenshots/notification_settings.png" width="200"/></td>
    <td><img src="screenshots/notification.png" width="200"/></td>
    <td></td>
  </tr>
</table>

## Author

Temirlan (KINGSM4N) - the whole project.