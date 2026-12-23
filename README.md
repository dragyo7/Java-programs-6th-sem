# Java Programs — Semester 6

Java lab programs from my sixth semester, covering object-oriented design, custom exceptions, file handling and Swing desktop GUIs.

[![License: MIT](https://img.shields.io/badge/License-MIT-f59e0b.svg)](LICENSE)
![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-5382A1)

## Programs

| Program | Type | What it shows |
|---|---|---|
| [`ATMSystem.java`](ATMSystem.java) | Console | Bank accounts with inheritance (`SavingsAccount`, `CurrentAccount`), custom exceptions (`InvalidPINException`, `InsufficientBalanceException`), overdraft limits and accounts saved to `accounts.dat` with serialization |
| [`ATMUI.java`](ATMUI.java) | Swing | Create account, login and dashboard windows on top of the ATM classes |
| [`SmartATMSystem.java`](SmartATMSystem.java) | Swing | Themed demo ATM: card + PIN login, deposit, withdraw, change PIN, logout |
| [`GymManagementSystem.java`](GymManagementSystem.java) | Swing | Login, member registration, Basic / Premium / VIP plans, fee calculator and a member table |
| [`StudentFileHandler.java`](StudentFileHandler.java) | Console | Add and list student records (roll no, name, course, marks) stored in `student.txt`, with I/O error handling |
| [`SmartExceptionDemo.java`](SmartExceptionDemo.java) | Console | Reads numbers from a file and finds the nearest one to an input, handling file and parse errors |
| [`SmartFileExplorerUI.java`](SmartFileExplorerUI.java) | Swing | Opens a text file and reports numbers found, largest / smallest / average, most frequent character, nearest match |
| [`PixelFileAssistant.java`](PixelFileAssistant.java) | Swing | File viewer with image and text preview, file details and quick text stats (numbers, average, most frequent word) |

## Run a program

Needs JDK 8 or newer. Each file compiles on its own, except `ATMUI`:

```bash
javac ATMSystem.java
java ATMSystem
```

Swap in any file name from the table. `ATMUI` uses the classes in `ATMSystem.java`, so compile both: `javac ATMSystem.java ATMUI.java`. GUI programs open a window; console programs read from the terminal.

`accounts.dat` and `student.txt` are sample data files created by `ATMSystem` and `StudentFileHandler`.

## Topics covered

Classes and inheritance · method overriding · custom checked exceptions · `try` / `catch` · file I/O and object serialization · Swing layouts, tables and dialogs · event handling

## Author

[Abhyudaya Aware](https://github.com/dragyo7) · Computer Engineering, SVPCET Nagpur

## License

[MIT](LICENSE)
