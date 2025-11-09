# FolderForge

A beautiful Java desktop application for organized file storage with modern UI/UX design.

## Features

- **Master Path Selection**: Set a base directory where all your organized folders will be created
- **Folder Creation**: Create named folders for better organization
- **Multi-File Upload**: Select and upload multiple files at once
- **Beautiful UI/UX**: Modern gradient design with smooth interactions
- **File Management**: Add, remove, or clear files before saving
- **Real-time Feedback**: Status messages to confirm successful operations or errors

## Screenshots

The application features:
- Gradient purple-blue theme
- Clean white card-based layout
- Intuitive file list view
- Easy-to-use browse buttons
- Visual feedback for all actions

## Requirements

- Java 17 or higher
- Maven 3.6 or higher

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd FolderForge
```

2. Build the project:
```bash
mvn clean install
```

## Running the Application

### Using Maven:
```bash
mvn javafx:run
```

### Using the JAR file:
```bash
java -jar target/FolderForge-1.0.0.jar
```

## How to Use

1. **Set Master Path**:
   - Click the "Browse" button next to "Master Path"
   - Select the directory where you want to organize your files
   - The selected path will be displayed in the text field

2. **Enter Folder Name**:
   - Type the name of the folder you want to create
   - This folder will be created inside the master path

3. **Add Files**:
   - Click "Add Files" button
   - Select one or multiple files to upload
   - Selected files will appear in the list
   - Use "Remove Selected" to remove individual files
   - Use "Clear All" to remove all files from the list

4. **Save**:
   - Click the "Save Files" button
   - The application will:
     - Create a new folder with your specified name in the master path
     - Copy all selected files into that folder
   - A success message will appear with the complete path

## Project Structure

```
FolderForge/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── folderforge/
│   │   │           └── FolderForgeApp.java
│   │   └── resources/
│   └── test/
│       └── java/
│           └── com/
│               └── folderforge/
├── pom.xml
└── README.md
```

## Technologies Used

- **Java 17**: Programming language
- **JavaFX 21**: Modern UI framework
- **Maven**: Build and dependency management

## Building Executable

To create a standalone executable JAR:

```bash
mvn clean package
```

The executable JAR will be created in `target/FolderForge-1.0.0.jar`

## License

MIT License

## Author

FolderForge Development Team

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.
