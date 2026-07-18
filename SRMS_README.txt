---- Student Record Management System (SRMS) ----

A console-based java application for managing student records, developed for the "Data Structures and Algorithms" practical assignment.

# Overview

SRMS lets an administrator register, process, search, display, and delete student records through a simple text menu. It demonstrates the practical use of three core data structures 'Array', 'Queue', and 'Stack' each assigned to a distinct responsibility within the system, rather than being used interchangeably.

# Data Structures Used

Data Structure -> Role in the System

(1). Array (Student) -> Primary in memory storage of confirmed student records. Supports indexed search, in place delete (with shifting), and full listing. 
(2). Queue(LinkedList as queue Student) -> Holds new student registrations in FIFO order until an admin explicitly processes them into permanent storage modeling a real registration/admission workflow.
(3). Stack(Object) -> Records the history of add/delete actions so the most recent one can be undone (LIFO) a classic Undo feature.

# Features

- Register a new student.
- Process the next pending registration.
- Delete a student record (with automatic array shifting).
- Undo the last add or delete action.
- Search a student by ID.
- Display all student records.
- View all pending registrations in the queue.

# Algorithms Implemented

Linear Search -> used to locate a student by ID (find index by id), O(n).
Array Shifting -> used to preserve contiguous storage on delete and on undo restore, O(n).
FIFO Processing -> the registration queue is served strictly in arrival order.
LIFO Undo -> the action history stack reverses only the single most recent operation.

# Project Structure

SRMS_Proj/
└── SRMS.java (Single-file application. Student class and SRMS main class).

# How to Run

'''bash
javac SRMS.java
java SRMS
'''
Then follow the on screen menu (1–8).

# Simple Usage

1. Choose "1" to register a student. it is placed in the registration queue.
2. Choose "2" to process the queue. the student moves into the main array.
3. Choose "6" to view all confirmed records.
4. Choose "3" to delete a record, then "4" to undo the delete if needed.

# Author

H. A. R. L. Perera.
Data Structures and Algorithms.
Department of Information and Communication Technology.
Faculty of Technological Studies, Uva Wellassa University of Sri Lanka.



