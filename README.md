#  Expense Splitter App (Splitwise Lite)

A simple yet powerful **Java-based expense splitting application** inspired by Splitwise.  
This project allows users to create groups, add expenses, view balances, and generate settlement plans.  
It uses **Core Java + JSON file storage**, making it lightweight and easy to run.

---

##  Features

###  Create Groups
- Add multiple members
- Supports storing multiple groups
- Data saved in JSON file

###  Add Expenses
- Add expenses paid by one person
- Automatically updates group total

###  View Balances
- Shows total spent
- Shows per-person share
- Shows individual balances (positive/negative)

###  Settlement Plan
- Automatically calculates:
  - Who owes whom
  - Minimum number of transactions
- Clean and readable output

###  JSON-Based Storage
- All data is stored in `database.json`
- No database setup required
- Lightweight and portable

###  CLI-Based Application
- Fully functional console interface
- Easy to run and understand

---

##  Project Structure
ExpenseSplitter/
│
├── src/
│ ├── Main.java
│ ├── models/
│ │ ├── User.java
│ │ ├── Group.java
│ │ └── Expense.java
│ ├── services/
│ │ ├── GroupService.java
│ │ └── StorageService.java
│ └── data/
│ └── database.json
│
├── lib/
│ └── json-20211205.jar
│
└── README.md


---

## How to Run the Project

### **1. Install Java**
Make sure you have **Java 8+** installed.

Check with: java -version


---

### **2️. Compile the project**

Run this inside the project folder:
javac -cp "lib/json-20211205.jar" -d out src/Main.java src/models/.java src/services/.jav


---

### **3️. Run the project**
Use: java -cp "lib/json-20211205.jar;out" Main


---

##  Dependencies

The project uses one external library:

- **org.json**  
  Downloaded as `json-20211205.jar`

This is used to read/write the JSON database file.








