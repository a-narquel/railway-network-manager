# 🚆 Railway Network Management System

A command-line railway network management system developed for the **Algorithms and Data Structures** course.  
This application simulates the operation of a railway network, allowing the creation and management of lines, stations, and train schedules through a structured set of commands.

The project focuses on applying fundamental Computer Science principles by designing and implementing custom data structures from scratch — **without relying on standard library data structure implementations**.

> 🎓 Academic Project — Developed in pairs as part of a second-year Computer Science curriculum.

---

## 📚 Project Overview

The objective of this project is to support the management of a railway network composed of multiple lines, each containing an ordered sequence of stations and associated train schedules.

The system processes commands via standard input and outputs results directly to the terminal, ensuring a simple and testable interface suitable for automated evaluation environments.

Key requirements included:

- Efficient data organization  
- Strong algorithmic design  
- Performance-aware implementations  
- Persistent system state between executions  

A major constraint of the project was the **manual implementation of core data structures**, reinforcing a deep understanding of their internal behavior and complexity trade-offs.

---

## 🧠 Technical Highlights

- ✅ Custom-built data structures (no reliance on library implementations)
- ✅ Algorithm-oriented design
- ✅ Modular architecture
- ✅ Persistent storage using Java serialization
- ✅ Command-driven execution model
- ✅ Focus on time and space complexity

---

## ⚙️ Command-Based Interface

The system operates entirely through commands that manipulate the railway network.

### 🚄 Network Management

| Command | Description |
|--------|------------|
| **IL** | Inserts a new railway line with an ordered list of stations |
| **RL** | Removes an existing railway line |
| **CL** | Lists all stations belonging to a given railway line |
| **CE** | Lists all railway lines that pass through a given station |

---

### ⏱️ Schedule Management

| Command | Description |
|--------|------------|
| **IH** | Inserts a new train schedule for a railway line |
| **RH** | Removes an existing schedule |
| **CH** | Lists all schedules for a railway line in a given direction |
| **LC** | Lists all trains passing through a specific station |

---

### 🎯 Route Optimization

| Command | Description |
|--------|------------|
| **MH** | Determines the best timetable between two stations based on the expected arrival time |

The system guarantees that schedules respect strict validity rules such as station order, increasing times, terminal departures, and the absence of train overtakes.

---

### 🛑 Application Control

| Command | Description |
|--------|------------|
| **TA** | Safely terminates the application, persisting the system state |
| **UNKNOWN** | Handles invalid or unsupported commands |

---

## 🏗️ Implementation Details

This project was intentionally developed **without using built-in data structure libraries**, requiring the creation of internal implementations for storing and managing:

- Railway lines  
- Stations  
- Train schedules  
- Network relationships  

This approach strengthened practical knowledge of:

- Abstract Data Types (ADTs)  
- Memory management  
- Complexity analysis  
- Efficient data access patterns  

---

## 💻 How the Application Works

1. The program starts and loads the previously saved system state.
2. Commands are read sequentially from standard input.
3. Each command is validated and executed.
4. Results are printed to standard output.
5. Before termination, the system state is serialized to disk.

This workflow ensures consistency across executions while maintaining predictable performance.

---

## 👨‍💻 Authors

Developed as a **pair programming project** for the Algorithms and Data Structures course.

**Tomás Silva**  
**André Narquel**
