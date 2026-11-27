# IMBDS

### Integrated Mobile Blood Donation System

## 1. Project Overview

IMBDS is an Android application designed to support blood donation
activities by connecting blood donors, doctors, and hospital reception
staff through a shared donation request workflow.

The application provides tools for managing donor information,
registering patients, creating blood donation requests, tracking request
acceptance, confirming completed donations, and viewing hospital blood
inventory.

The application uses a local SQLite database for data storage.

## 2. Features

-   User registration and login.
-   Separate interfaces for three user roles.
-   Donor profile management.
-   Doctor profile management.
-   Receptionist profile management.
-   Patient registration.
-   Blood donation request creation.
-   Donor search based on blood type and city.
-   Donor request acceptance.
-   Previous donation request listing.
-   Donation completion confirmation.
-   Hospital blood inventory management.
-   Blood inventory search by patient ID.

## 3. User Roles

### Donor

-   Register and log in.
-   View and update personal information.
-   View incoming donation requests.
-   Accept donation requests.
-   Review donation request records.

### Doctor

-   Register and log in.
-   View and update profile information.
-   Register patients.
-   Search for potential donors based on blood type and hospital city.
-   Create donation requests for patients.

### Receptionist

-   Register and log in.
-   View and update profile information.
-   Search for donation requests using the request ID.
-   Confirm donation completion.
-   View hospital blood inventory.
-   Search blood inventory by patient ID.

## 4. Application Workflow

1.  Users register as donors, doctors, or receptionists.
2.  Doctors register patients and select their hospitals.
3.  Doctors create donation requests for patients.
4.  The application searches for donors matching the requested blood
    type and hospital city.
5.  Donors can review and accept incoming requests.
6.  Reception staff search for donation requests and confirm completed
    donations.
7.  Confirmed donations are recorded in the hospital blood inventory.
8.  Reception staff can view and search the available inventory.

## 5. Technology Stack

  Technology            Usage
  --------------------- ------------------------------------
  Java                  Android application development
  Android SDK           Android platform
  SQLite                Local database
  SQLiteOpenHelper      Database creation and management
  XML                   User interface layouts
  AndroidX AppCompat    Android compatibility
  Material Components   UI components
  ConstraintLayout      Layout management
  Gradle                Build automation
  JUnit                 Unit testing
  Espresso              Instrumented UI testing dependency

## 6. Database Structure

The application uses a local SQLite database named `bloodBankDB.db`.

The database contains seven tables:

  Table               Description
  ------------------- --------------------------------------------
  `hospital`          Hospital information
  `donor`             Blood donor information
  `doctor`            Doctor information
  `reception`         Reception staff information
  `patient`           Patient information
  `donationrequest`   Blood donation requests and their statuses
  `bloodBank`         Blood inventory records

Foreign key relationships are defined in the database schema. Foreign
key enforcement at runtime has not been verified.

## 7. Project Structure

``` text
IMBDS/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/IMBDS/
│   │   │   ├── res/
│   │   │   └── AndroidManifest.xml
│   │   ├── test/
│   │   └── androidTest/
│   ├── build.gradle
│   └── proguard-rules.pro
├── gradle/
│   └── wrapper/
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle
└── .gitignore
```

## 8. Requirements

The project configuration uses:

-   Android Studio with Android SDK support.
-   JDK 11 (used in the verified build environment).
-   Android SDK Platform 30.
-   Android Build Tools 30.0.3.
-   Gradle Wrapper 6.7.1.
-   Android Gradle Plugin 4.2.1.

The configured Android SDK values are:

  Setting              Value
  -------------------- ---------------------
  Minimum SDK          27
  Compile SDK          30
  Target SDK           30
  Application ID       `com.example.IMBDS`
  Version Code         1
  Version Name         1.0
  Java Compatibility   Java 8

## 9. Build Instructions

1.  Clone or download the project.
2.  Open the project in Android Studio.
3.  Allow Gradle to synchronize the project dependencies.
4.  Ensure the required Android SDK components are installed.
5.  Build the debug application.

Alternatively, on Windows, run:

``` powershell
.\gradlew.bat assembleDebug
```

The debug APK is generated at:

``` text
app/build/outputs/apk/debug/app-debug.apk
```

## 10. Testing Status

The following checks were performed during project review:

  Check                       Result
  --------------------------- --------------------
  Gradle task configuration   Passed
  Debug APK assembly          Passed
  Unit test task              Passed
  Existing unit tests         1 passed, 0 failed
  Instrumented tests          Not executed
  Android Lint                Not completed

The existing unit test is a basic arithmetic example and does not
provide comprehensive coverage of application functionality.

The Android Lint task could not run in offline mode because the required
Lint dependency was not available in the local Gradle cache.

## 11. Known Limitations

The following issues were identified during source-code review and have
not been corrected:

-   Passwords are stored and compared directly rather than using a
    password-hashing mechanism.
-   Database upgrades currently drop and recreate existing tables, which
    can result in data loss.
-   The donor deletion method is not implemented.
-   Some database operations report success without verifying the actual
    database operation result.
-   Donation completion does not adequately prevent repeated
    confirmation and duplicate inventory entries.
-   Some database cursors are not consistently closed or checked for
    empty results.
-   Some input validation and database field naming inconsistencies
    remain.
-   Automated application functionality testing is limited.
-   The configured Android Gradle Plugin and several dependencies are
    relatively old.

**This project should be considered a development-stage application and
requires further security and functional testing before production
deployment.**

## 12. Future Improvements

Potential improvements include:

-   Implement secure password hashing.
-   Improve database upgrade and migration handling.
-   Add reliable validation for database operations.
-   Prevent duplicate donation completion.
-   Introduce database transactions for related donation operations.
-   Improve input validation and error handling.
-   Expand unit and instrumented test coverage.
-   Complete Android Lint analysis.
-   Upgrade Android build tools and dependencies.
-   Improve role-based access control.

## 13. License

**Copyright (c) 2026 Abdulrahman M. Shukr — IMBDS Project.**

All Rights Reserved.

All rights to this project, including its source code, documentation,
design, and original materials, are reserved by the copyright holder.

No part of this project may be copied, modified, distributed,
published, or used without prior written permission from the copyright holder.

Third-party libraries, tools, and assets remain subject to their
respective licenses.