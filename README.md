# 🌐 Browser History Design

> A Java implementation of a browser history system using a **Doubly Linked List** for efficient back/forward navigation and an **ArrayList** for maintaining permanent browsing history.

<p align="center">
  <a href="https://github.com/MPhoenixs/BrowserHistory-design">
    <img src="https://img.shields.io/badge/💻%20Source%20Code-GitHub-black?style=for-the-badge&logo=github" alt="GitHub Repository">
  </a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-orange?style=for-the-badge&logo=openjdk" alt="Java">
  <img src="https://img.shields.io/badge/Data%20Structure-Doubly%20Linked%20List-blue?style=for-the-badge" alt="Doubly Linked List">
  <img src="https://img.shields.io/badge/Concept-Object%20Oriented%20Design-purple?style=for-the-badge" alt="OOP">
</p>

---

## 📌 Overview

This project implements the core navigation behavior of a web browser's history.

It models how browsers handle:

* 🌐 Visiting a new webpage
* ◀️ Moving backward through history
* ▶️ Moving forward through history
* 📍 Tracking the current webpage
* 🧭 Maintaining the active navigation chain
* 📜 Maintaining a permanent record of visited URLs

The navigation structure is implemented using a **Doubly Linked List**, where every webpage maintains references to both its previous and next page. A separate `ArrayList` stores all visited URLs as a permanent history log.

---

## ✨ Features

### 🌐 Visit a Page

Visit a new URL from the current page.

```java
bh.visit("facebook.com");
```

If the user had previously navigated backward, visiting a new page removes the forward navigation chain, similar to how a real browser behaves.

---

### ◀️ Back Navigation

Move backward by a specified number of steps.

```java
bh.back(2);
```

The current pointer moves through the previous nodes until either:

* The requested number of steps is reached, or
* The beginning of the history chain is reached.

---

### ▶️ Forward Navigation

Move forward through the existing navigation chain.

```java
bh.forward(1);
```

Forward navigation stops when the requested number of steps is reached or there is no next page.

---

### 📍 Current Page

Retrieve the currently active webpage:

```java
bh.getCurrent();
```

---

### 🧭 Navigation Chain

Retrieve the current navigation chain:

```java
bh.getChainHistory();
```

Example:

```text
google.com -> facebook.com -> [instagram.com]
```

The page inside `[ ]` represents the current page.

---

### 📜 Permanent History

The project also maintains a separate log of all visited URLs:

```java
bh.getAllHistory();
```

Unlike the navigation chain, this log retains URLs that may have been removed from the active back/forward chain.

---

## 🧠 Data Structure Design

The project uses two primary data structures.

### 1. Doubly Linked List

The navigation history is represented using nodes containing:

```java
class Node {
    String url;
    Node prev;
    Node next;
}
```

Each node points to:

```text
Previous Page ← Current Page → Next Page
```

This allows efficient movement in both directions.

```text
┌─────────────┐      ┌─────────────┐      ┌─────────────┐
│ google.com  │ ⇄    │ facebook.com│ ⇄    │ instagram.com│
└─────────────┘      └─────────────┘      └─────────────┘
                           ▲
                           │
                        current
```

The implementation maintains `head`, `tail`, and `current` pointers to manage the navigation chain.

---

### 2. ArrayList

A separate `ArrayList<String>` stores every visited URL:

```java
private List<String> log;
```

This provides a permanent record of visits even when forward history is discarded after visiting a new page.

---

## 🔄 Navigation Behavior

Consider the following sequence:

```text
Visit Google
       ↓
Visit Facebook
       ↓
Visit YouTube
       ↓
Back
       ↓
Visit Instagram
```

Initially:

```text
Google → Facebook → YouTube
                    ↑
                  current
```

After `back(1)`:

```text
Google → Facebook → YouTube
           ↑
         current
```

Then visiting Instagram:

```text
Google → Facebook → Instagram
                     ↑
                   current
```

The previous forward page (`YouTube`) is removed from the active navigation chain.

However, the permanent history still contains:

```text
Google
Facebook
YouTube
Instagram
```

This distinction between **navigation history** and **permanent visit history** is one of the key design aspects of the project.

---

## ⏱️ Complexity Analysis

| Operation           | Time Complexity |
| ------------------- | --------------: |
| `visit()`           |            O(k) |
| `back()`            |            O(n) |
| `forward()`         |            O(n) |
| `getCurrent()`      |            O(1) |
| `getChainHistory()` |            O(n) |
| `getAllHistory()`   |            O(n) |

Where:

* `n` = number of pages in the navigation chain
* `k` = number of forward pages removed when visiting a new URL after going backward

### Space Complexity

```text
O(n + m)
```

where:

* `n` = pages in the active navigation chain
* `m` = total pages stored in the permanent history log

---

## 🛠️ Tech Stack

| Technology            | Usage                                 |
| --------------------- | ------------------------------------- |
| ☕ Java                | Core implementation                   |
| 🔗 Doubly Linked List | Browser navigation                    |
| 📋 ArrayList          | Permanent history                     |
| 🧱 OOP                | Class and object design               |
| 🖥️ NetBeans          | Project structure/build configuration |

The repository contains a standard Java project structure with `src/browserhistory`, `build.xml`, and NetBeans project metadata.

---

## 📂 Project Structure

```text
BrowserHistory-design/
│
├── build/
│
├── nbproject/
│   └── NetBeans project configuration
│
├── src/
│   └── browserhistory/
│       └── Browserhistory.java
│
├── build.xml
├── manifest.mf
└── README.md
```

---

## ▶️ Running the Project

### 1. Clone the repository

```bash
git clone https://github.com/MPhoenixs/BrowserHistory-design.git
```

### 2. Navigate to the project

```bash
cd BrowserHistory-design
```

### 3. Compile the Java file

```bash
javac -d build/classes src/browserhistory/Browserhistory.java
```

### 4. Run the application

```bash
java -cp build/classes browserhistory.Browserhistory
```

---

## 🧪 Example

The included `main()` method demonstrates the basic navigation flow:

```java
Browserhistory bh = new Browserhistory("google.com");

bh.visit("facebook.com");
bh.back(1);
bh.visit("instagram.com");

System.out.println("Navigation Chain: " + bh.getChainHistory());
System.out.println("Permanent History: " + bh.getAllHistory());

bh.printChain();
```

Example output:

```text
Navigation Chain: [google.com, instagram.com]

Permanent History: [google.com, facebook.com, instagram.com]

google.com -> [instagram.com]
```

---

## 🎯 Key Concepts Demonstrated

This project demonstrates several important **Data Structures & Algorithms** and **Object-Oriented Programming** concepts:

* 🔗 Doubly Linked Lists
* 🔄 Bidirectional traversal
* 📌 Pointer/reference manipulation
* 🧠 State management
* 📋 Dynamic arrays
* ⏱️ Time and space complexity
* 🧱 Encapsulation
* 🏗️ Object-oriented design
* 🌐 Real-world data structure modeling

---

## 🚀 Possible Improvements

Future versions could include:

* [ ] Add browser tabs
* [ ] Add bookmarks
* [ ] Add timestamps for visited pages
* [ ] Add search functionality
* [ ] Add history deletion
* [ ] Add history persistence using files/database
* [ ] Add a graphical user interface
* [ ] Add multiple browser profiles
* [ ] Add undo/redo functionality
* [ ] Add unit tests
* [ ] Improve `visit()` to achieve O(1) forward-history deletion using a different ownership strategy

---

## 💡 Why a Doubly Linked List?

A browser needs to move in **both directions**:

```text
Back  ←──────── Current ────────→  Forward
```

A singly linked list would make backward navigation inefficient because there is no direct reference to the previous page.

A doubly linked list naturally supports:

```text
current.prev
current.next
```

making it a natural data structure for browser-style navigation.

---

## 👨‍💻 Author

### Mayank Tyagi

**Software Developer | Competitive Programmer | Embedded Systems Enthusiast**

* 🐙 GitHub: [@MPhoenixs](https://github.com/MPhoenixs)
* 💻 Repository: [BrowserHistory-design](https://github.com/MPhoenixs/BrowserHistory-design)

---

## ⭐ Support

If you found this project useful or interesting, consider giving the repository a ⭐ on GitHub!

<p align="center">
  <a href="https://github.com/MPhoenixs/BrowserHistory-design">
    ⭐ Star this repository
  </a>
</p>

---

## 📄 License

This project is intended for educational and demonstration purposes.
