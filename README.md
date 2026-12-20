# Library Management System

A console-based Library Management System written in plain Java (no frameworks). It manages books, patrons and lending, and shows how common **design patterns** and **SOLID principles** fit together in a small, well-structured codebase.

## Features

- **Book management** – add, remove and update books; search by title, author or ISBN
- **Patron management** – register, update and remove patrons; search by ID or email
- **Lending** – check out and return books, with validation for unknown patrons/books and already-borrowed books
- **Inventory tracking** – knows which books are currently borrowed and which are available
- **Borrowing history** – every checkout is recorded per patron with borrow and return dates
- **Recommendations** – suggests other books by authors the patron has borrowed before

## Tech stack

- Java 17
- No external dependencies (standard library only, `java.util.logging` for logs)
- Built in Spring Tool Suite / Eclipse

## Project structure

```
src/com/library
├── Main.java                         # Demo: runs an end-to-end lending flow
├── exception
│   └── LibraryException.java         # Unchecked exception for business-rule errors
├── factory
│   └── BookFactory.java              # Factory for creating Book objects
├── model
│   ├── Book.java                     # Title, author, ISBN, publication year
│   ├── Patron.java                   # Patron details + borrowing history
│   └── BorrowRecord.java             # A single checkout (borrow/return dates)
├── observer
│   ├── Observer.java                 # Observer interface
│   ├── NotificationService.java      # Subject: registers and notifies observers
│   └── PatronNotification.java       # Prints notifications for a patron
├── service
│   ├── BookService.java              # Book CRUD and search
│   ├── PatronService.java            # Patron CRUD and search
│   ├── InventoryService.java         # Tracks borrowed/available books by ISBN
│   └── LendingService.java           # Checkout and return workflow
└── strategy
    ├── RecommendationStrategy.java   # Strategy interface
    └── BorrowingHistoryRecommendation.java  # Recommends by previously borrowed authors
```

## Design patterns used

| Pattern | Where | Why |
|---|---|---|
| **Factory** | `BookFactory` | Centralises object creation so construction logic can change in one place |
| **Strategy** | `RecommendationStrategy`, `BorrowingHistoryRecommendation` | New recommendation algorithms can be plugged in without changing callers |
| **Observer** | `Observer`, `NotificationService`, `PatronNotification` | Lets patrons be notified of events (e.g. a reserved book becoming available) without coupling to the lending logic |

## SOLID principles applied

- **Single Responsibility** – books, patrons, inventory and lending each have their own service
- **Open/Closed** – new recommendation strategies or observers can be added without modifying existing classes
- **Liskov Substitution** – any `RecommendationStrategy` or `Observer` implementation can replace another
- **Interface Segregation** – small, focused interfaces (`Observer`, `RecommendationStrategy`)
- **Dependency Inversion** – `LendingService` receives its collaborating services through its constructor

## Class overview

```
LendingService ──uses──> BookService, PatronService, InventoryService
Patron ──has many──> BorrowRecord ──refers to──> Book
RecommendationStrategy <|── BorrowingHistoryRecommendation
Observer <|── PatronNotification      NotificationService ──notifies──> Observer
```

## How to run

### In STS / Eclipse
1. **File → Import → Git → Projects from Git** (or Existing Projects into Workspace if already cloned)
2. Open `src/com/library/Main.java`
3. Right-click → **Run As → Java Application**

### From the command line
```bash
git clone https://github.com/SainathSaiNM/LibraryManagementSystem.git
cd LibraryManagementSystem
javac -d out $(find src -name "*.java")
java -cp out com.library.Main
```
On Windows PowerShell, compile with:
```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out com.library.Main
```

## Sample output

```
Book added successfully: Clean Code
Book added successfully: Java Basics
Book added successfully: Clean Architecture
Patron registered successfully.
INFO: Book checkout successful.

Borrowing History:
Clean Code | Borrowed: <today's date> | Returned: null

Book returned successfully.

Search Results:
Clean Code
Clean Architecture

Recommended Books:
Clean Architecture
```

## Possible enhancements

- Wire `NotificationService` into `LendingService` (e.g. notify on checkout, return, or reservation)
- Add book reservations and due dates with overdue fines
- Support multiple library branches and book transfers between them
- Persist data to a database (JDBC / JPA) instead of in-memory lists
- Add unit tests with JUnit
- Expose the services as a REST API with Spring Boot

## Author

**Sainath** – [GitHub @SainathSaiNM](https://github.com/SainathSaiNM)
