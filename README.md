# JavaFX Student Registration Application

A simple JavaFX application for student registration with input validation and MVC architecture implementation.

## Overview

This is a JavaFX-based student registration application that allows users to enter student information including name, age, and email address. The application implements the Model-View-Controller pattern and provides validation with user-friendly alert dialogs for feedback.

## Features

- **Student Registration Form** with the following fields:
  - Name (text field)
  - Age (Spinner with range 1-120)
  - Email (text field)
  - Submit button

- **Input Validation** with error messages for:
  - Empty fields
  - Invalid email format

- **Success Confirmation** dialog displaying registered user details

- **Automatic Form Reset** after successful registration

## Technology Stack

- Java SE 8+
- JavaFX
- FXML for UI design
- Scene Builder (for visual FXML editing)
- Apache NetBeans IDE

## Project Structure
```
JavaFXMVCPattern/
├── src/
│   ├── controller/
│   │   └── MainFXMLController.java      # Controller handling user interactions
│   ├── model/
│   │   └── User.java                     # User model with attributes
│   ├── ui/
│   │   ├── FXMain.java                   # Main application class
│   │   └── MainFXML.fxml                 # FXML layout file
│   └── module-info.java                  # Java module configuration
├── validation/               # Screenshots of application validation 
└── README.md
```

## Installation & Setup

### Prerequisites

Your development environment must include Java Development Kit version 8 or higher and JavaFX SDK. Apache NetBeans IDE is recommended with JavaFX support configured. Scene Builder is optional but recommended for visual FXML editing.

### Setup Instructions

1. Download and install JavaFX SDK from [OpenJFX](https://openjfx.io/)
2. Download Scene Builder from [Gluon](https://gluonhq.com/products/scene-builder/)
3. Open Apache NetBeans and configure JavaFX library:
   - Tools → Libraries → New Library
   - Name it "JavaFX" and add JavaFX SDK JAR files
4. Link Scene Builder in NetBeans:
   - Tools → Options → Java → JavaFX
   - Set Scene Builder Home path
5. Open the project in NetBeans
6. Ensure module-info.java is properly configured
7. Run FXMain.java from the ui package

## Running the Application

1. Open the project in NetBeans IDE
2. Ensure JavaFX libraries are properly configured in your project
3. Run `FXMain.java` from the ui package
4. The registration form window will appear

## How to Use

1. Enter the student's name in the Name field
2. Use the spinner to select the student's age (range: 1-120)
3. Enter a valid email address in the Email field
4. Click the Submit button
5. If validation passes, a success dialog displays the registered information
6. The form automatically clears for the next entry
7. If validation fails, an alert dialog shows the specific error

## Validation Rules

- **Name**: Required, cannot be empty or whitespace only
- **Age**: Must be between 1 and 120 (enforced by spinner)
- **Email**: Required, must contain "@" and "." characters

## MVC Architecture

**Model**: `User.java` contains student attributes (name, age, email) with constructor, getters, setters, and toString method for formatted output

**View**: `MainFXML.fxml` defines the user interface layout created with FXML, separating presentation from logic

**Controller**: `MainFXMLController.java` handles user interactions, performs validation, creates User objects, and manages alert dialogs

## Key Implementation Details

### Controller Initialization

The controller implements the Initializable interface and configures the age spinner with a value factory that sets the range from 1 to 120 with an initial value of 18.

### Validation Logic

The submit method performs comprehensive validation by checking for empty fields, validating email format through simple string operations, and displaying appropriate alert dialogs for different scenarios including warnings for missing data, errors for invalid email, information dialogs for success, and error dialogs for unexpected exceptions.

### Alert System

The application uses a centralized showAlert method that creates and displays Alert dialogs with customizable message content, alert type for different severity levels, and header text for context. This approach ensures consistent user feedback throughout the application.

### Module Configuration

The module-info.java file properly configures JavaFX modules by requiring javafx.controls and javafx.fxml, opening packages to javafx.fxml and javafx.graphics for reflection access, and exporting the ui package as the main module.

## Resources

- [OpenJFX Documentation](https://openjfx.io/openjfx-docs/)
- [Scene Builder Download](https://gluonhq.com/products/scene-builder/)
- [JavaFX NetBeans Setup Tutorial](https://youtu.be/9XJicRt_FaI?si=2jRTimdJjYi6DveV)
- [AWT vs Swing vs JavaFX Comparison](https://www.geeksforgeeks.org/java-awt-vs-java-swing-vs-java-fx/)