CSE202 Banking System (JavaFX + JDBC)
=======================================

This project is a pure Java application using JavaFX for the GUI and JDBC (H2) for the database.
There is NO JavaScript or Web code in this folder.

Prerequisites:
--------------
1. JDK 17 or higher.
2. JavaFX SDK (if not included in your JDK).
3. H2 Database Engine (h2.jar) added to your classpath.

Project Structure:
------------------
src/
  ├── model/              # Domain entities (Account, Customer, etc.)
  ├── dao/                # Data Access Objects (Database operations)
  ├── controller/         # Controllers logic
  ├── gui/                # JavaFX Views (Login, Dashboard)
  └── util/               # Database connection and setup

How to Run:
-----------
1. Compile all java files. Ensure JavaFX and H2 jars are in classpath.
2. Run `util.DatabaseSetup` first to create the database tables.
   > java -cp ... util.DatabaseSetup
3. Run `gui.RegisterView` to create a new customer account.
   > java -cp ... gui.RegisterView
4. Run `gui.LoginView` to launch the main application.
   > java -cp ... gui.LoginView

Note:
-----
This project was generated in a web-based environment. The web preview you see
in the browser is a simulation. This folder contains the actual Java source code.
