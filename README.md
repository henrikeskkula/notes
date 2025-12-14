## Notes CLI Tool

A simple Java command-line program for managing notes in a collection.

---

## Description

This application allows users to view, add, and delete single-line notes using an interactive menu. Notes are saved to text files so they persist between runs.

---

## Requirements

- Java JDK 8 or higher
- Unix-like shell (Linux / macOS / WSL) for build commands

---

## Build and Run

Clean previous build directory:

```bash
rm -rf build
```
Removes any previously compiled class files to ensure a clean build.

Compile the project:

```bash
javac -d build $(find notes -name "*.java")
```
Compiles all Java source files in the `notes` package and places the output in the `build` directory.

Run the program:

```bash
java -cp ./build notes.Notes packing_list
```
Starts the application using the `packing_list` collection.

---

## Menu Options

1. Show notes
2. Add a note
3. Delete a note
4. Exit

---

## Usage

Start the program by providing a collection name:

```bash
java -cp ./build notes.Notes packing_list
```

Once running, choose an option from the menu by entering its number.

### Example Commands

Show notes:

```text
> 1
```

Add a note:

```text
> 2
self-lacing shoes
```

Delete a note:

```text
> 3
003
```

Exit the program:

```text
> 4
```
---

## Help

If no collection name is provided, or if `-h` / `--help` is used, the following message is shown:

```text
Usage: java Notes.java [COLLECTION]
This tool allows users to manage short single-line notes within a collection.

```

---

## Data Storage

- Each collection is stored in its own `.txt` file
- Files are created automatically if they do not exist
- Notes are saved after every change

---

## Authors

- Henri Keskküla – core implementation
- Juhan Suits – documentation and testing
