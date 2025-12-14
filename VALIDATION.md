## Validation

- The program runs with one collection name as an argument
- A help/usage message is shown when arguments are wrong or --help is used
- The program shows a menu and keeps running until Exit is chosen
- The user can show, add, and delete notes
- Notes are saved in a text file and persist between runs
- The program does not crash on bad input 
    - attempt to save an empty note throws an error message and the note is not saved
    - attempt to delete a note that does not exist throws an error message "invalid note number"
    - delete "0" cancels the operation
- A README.md explains how to run and use the program