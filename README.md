# MENUMINT

A Java console/application project for managing menu items and persistence via `menumint.dat`.

## Project Structure

- `Main.java` — Application entry point and user flow
- `MenuItem.java` — Data model representing a menu item
- `MenuRepository.java` — Data access / storage handling
- `MenuService.java` — Business logic for menu operations
- `menumint.dat` — Saved/seed data file

## Prerequisites

- Java Development Kit (JDK) 17 or newer (or any recent JDK supporting your source files)

## Compile & Run

Open a terminal inside the project directory:

```bash
javac *.java
java Main
