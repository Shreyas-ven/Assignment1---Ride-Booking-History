# Ride Booking History System (Linked List in Java)

## 📌 Project Overview

The **Ride Booking History System** is a Java console-based mini project that manages ride booking records using a **Singly Linked List** data structure.

This project simulates a basic ride-history feature similar to apps like cab booking or taxi services, where users can add rides, view previous rides, search rides, delete recent rides, and reverse ride history.

---

## 🎯 Objectives

* Store ride booking details dynamically
* Add new rides to history
* Display all booked rides
* Delete the most recent ride
* Search rides by pickup/drop location
* Reverse the ride history
* Demonstrate practical use of Linked List operations

---

## 🛠️ Technologies Used

* Java
* IntelliJ IDEA / VS Code / Eclipse
* Git & GitHub

---

## 📚 Concepts Used

* Classes & Objects
* Singly Linked List
* Nodes
* Dynamic Memory Allocation
* Traversal
* Searching
* Deletion
* Reversal of Linked List
* Menu Driven Program

---

## 📂 Project Structure

```text id="v83pj8"
Ride-Booking-History-System/
│── Main.java
│── README.md
```

---

## 🧠 How It Works

Each ride contains:

* Ride ID
* Pickup Location
* Drop Location
* Fare Amount

Each ride is stored inside a linked list node.

The program allows the user to perform operations through a menu system.

---

## 🔧 Features

### 1️⃣ Add Ride

Stores a new ride at the end of the linked list.

### 2️⃣ Display Rides

Shows all stored ride records.

### 3️⃣ Delete Last Ride

Removes the most recently added ride.

### 4️⃣ Search Ride

Search ride using:

* Pickup location
* Drop location

### 5️⃣ Reverse History

Reverses the linked list order.

### 6️⃣ Exit

Closes the program.

---

## 💻 Sample Output

```text id="e7i4r4"
--- Ride Booking History System ---
1. Add Ride
2. Display Rides
3. Delete Last Ride
4. Search Ride
5. Reverse History
6. Exit

Enter choice: 1
Enter Ride ID: 101
Enter Pickup Location: Whitefield
Enter Drop Location: Marathahalli
Enter Fare: 250
Ride Added.
```

---

## 🧱 Data Structure Used

## Singly Linked List

Each node stores:

```text id="6h9xok"
Ride Data + Address of Next Node
```

Example:

```text id="xt3z5f"
[Ride1] -> [Ride2] -> [Ride3] -> null
```

---

## 🔁 Linked List Operations Implemented

### Insertion at End

Used while adding ride history.

### Traversal

Used while displaying all rides.

### Delete Last Node

Used for deleting recent ride.

### Search Node

Used for location search.

### Reverse Linked List

Used for reversing booking history.

---

## ▶️ How to Run

1. Clone repository

```bash id="0v0j7s"
git clone git@github.com:Shreyas-ven/Ride-Booking-History-System.git
```

2. Open project in IntelliJ / VS Code

3. Compile and Run

```bash id="dgj0z4"
javac Main.java
java Main
```

---

## 📈 Future Enhancements

* GUI version using Java Swing
* Store data in file/database
* Update ride details
* Delete specific ride by ID
* Sort rides by fare/date
* Generate ride bill receipt

---

## 🎓 Academic Relevance

This project demonstrates real-world use of linked lists in:

* Cab booking apps
* Transaction history systems
* Order history systems
* Browser history management
* Undo/Redo systems

---

## 👨‍💻 Author

**Shreyas V**

---

