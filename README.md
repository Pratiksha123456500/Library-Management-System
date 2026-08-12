# 📚 Library Management System

A desktop-based *Library Management System* developed using *Java Swing, JDBC, and MySQL*.  
The application helps manage books, search books, issue books to students, and handle book returns through an easy-to-use graphical interface.

## ✨ Features

- 🔐 *Admin Login*
  - Secure admin authentication using MySQL database.
  
- 📖 *Add Books*
  - Add new books with:
    - Book Name
    - Author
    - Category
    - Quantity

- 👀 *View Books*
  - Display all available books in a structured table.

- 🔎 *Search Books*
  - Search books by book name.

- 📤 *Issue Books*
  - Issue books to students.
  - Store student name, book ID, and issue date.

- 📥 *Return Books*
  - Return previously issued books.
  - Automatically update the book quantity.
  - Store the return date.

- 🚪 *Logout*
  - Return safely to the admin login screen.

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Core application development |
| Java Swing | Graphical User Interface |
| JDBC | Database connectivity |
| MySQL | Data storage |
| XAMPP | Local MySQL server |
| VS Code | Development environment |
| Git & GitHub | Version control |


## How to run
Compile: javac -cp ".;..\lib\mysql-connector-j.26.7.0.jar" *.java
Run :  java -cp ".;..\lib\mysql-connector-j.26.7.0.jar" Main



## 🗂️ Project Structure

```text
Library-Management-System/
│
├── Main.java
├── LoginFrame.java
├── DashboardFrame.java
├── DBConnection.java
├── AddBookFrame.java
├── ViewBooks.java
├── SearchBook.java
├── IssueBook.java
├── ReturnBook.java
│
└── README.md
