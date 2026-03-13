# Patient Management System (Java, Maven)

A console-based Patient Management System built in Java using Maven. The application simulates a clinic workflow with a waiting room queue, patient history system, and menu-driven interface.

## Features

### Waiting Room Queue
- Add new patients
- Serve the next patient in line
- Insert emergency patients at any position
- View the full queue

### Patient History
- Automatically records each served patient's visit
- Stores diagnosis and treatment notes
- Navigate through history (newest, oldest, next, previous)

### Console Application
Interactive menu with options to add patients, serve patients, insert emergency cases, view waiting room, browse history, and exit.

## Project Structure

```
PMSystem/
├── pom.xml
└── src/
    ├── main/java/com/patientmanagement/
    │   ├── Patient.java
    │   ├── WaitingRoomQueue.java
    │   ├── PatientRecord.java
    │   ├── PatientHistory.java
    │   └── PatientManagementApp.java
    └── test/java/com/patientmanagement/
        ├── WaitingRoomQueueTest.java
        └── PatientHistoryTest.java
```

## Requirements

- Java 21 (or Java 17+)
- Maven 3.9+

## Running the Application

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.patientmanagement.PatientManagementApp"
```

## Running Tests

```bash
mvn test
```

Expected output: `BUILD SUCCESS` with 9 tests passing.

## Technologies Used

- Java 21
- Maven
- JUnit 5
- Custom data structures (LinkedList, Doubly Linked List)

## Documentation 
Below are the required written explanations for the midterm.

1. Why was a Queue appropriate for the waiting room?
A queue follows the First-In, First-Out (FIFO) principle, which matches how real clinics operate. The first patient to arrive should be the first patient served. This ensures fairness, safety, and predictable ordering.

2. Explain the FIFO principle.
FIFO means the first item added is the first item removed.
In a hospital context, the first patient who checks in should be the first one seen unless an emergency occurs.

3. Explain what could happen if a stack was used instead of a queue.
A stack uses Last-In, First-Out (LIFO).
This would cause:
- The most recently arrived patient to be served first
- Earlier patients waiting indefinitely
- Unsafe and unfair medical workflow
- Completely incorrect real-world behavior
Using a stack would break the logic of a waiting room.

4. Suggest ways you could improve this system.
Possible improvements:
- Add priority queue triage levels
- Add persistent storage (file or database)
- Add search functionality for patient records
- Add GUI interface
- Add patient profiles with more detailed medical information
- Add statistics (average wait time, number of patients served, etc.)

5. Why is a Doubly Linked List appropriate for patient history?
A doubly linked list allows:
- Efficient forward and backward navigation
- Constant-time movement between records
- Easy insertion of new records without shifting elements
- Natural representation of chronological history
This matches the requirement to browse history in both directions.

6. What would happen if you forgot to update next/previous pointers in the DLL?
Forgetting to update pointers can cause:
- Broken links between nodes
- Lost or unreachable records
- Infinite loops
- Null pointer exceptions
- Incorrect navigation (skipping or repeating records)
Pointer integrity is essential for a working DLL.

7. Explain why a Doubly Linked List works in this case compared to an Array or ArrayList.
A DLL is better because:
- Arrays/ArrayLists require index management
- Arrays/ArrayLists require shifting elements when inserting
- DLL allows constant-time navigation without indexes
- DLL supports smooth forward/backward browsing
For a history viewer, a DLL is the most natural and efficient structure

## Author
Brandon Maloney and SD14 

