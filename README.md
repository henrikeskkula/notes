# Notes CLI Tool

A simple Java command-line program for managing notes in a collection.

---

## Description

This program allows users to view, add, and delete single-line notes using an interactive menu. Notes are saved to a text file so they persist between runs.

---

## Requirements

* Java JDK 8 or higher

---

## Build and Run

Compile:

```bash
javac Notes.java
```

Run:

```bash
java Notes.java [COLLECTION]
```

Example:

```bash
java Notes.java packing_list
```

---

## Usage

If no collection name is provided, or if `-h` / `--help` is used, the following message is shown:

```text
Usage: java Notes.java [COLLECTION]
```

---

## Menu Options

1. Show notes
2. Add a note
3. Delete a note
4. Exit

---

## Data Storage

* Each collection is stored in its own text file
* Files are created automatically if they do not exist

---

## Contributors

* Henri Keskküla
* Juhan Suits

---

## Notes

This project demonstrates basic CLI design, file handling, and error handling in Java.
