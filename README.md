# CS_OOP_Final_project

This project is a system for a movie theatre. 

# Compile:
type "make" in the terminal.

# Run:
type "make run" in the terminal.

# Files (Non Java):
.gitignore - This file is to instruct git to ignore files that do not need to be saved in the repo.
makefile - Used to compile, run and package to a jar file.
manifest.txt - File to specify the main class.

# Functionality:

# Manager:
The manager is the first entity to be created. The project stores the serealized object of the manager. If the file is present then the manager object is loaded else a new manager is created.
To create a new manager, the user has to enter the default password "whoismanager" to complete creating the manager object.

The manager has the ability to 
- add/remove/list movies
- add/remove/list employees
- add/remove/list members

# Movies:
Movies that are currently showing in the theatre.

# Employees:
There are 2 types of employees:
1. Booker - Sells movie tickets to the customers.
2. Concession Worker - Works in the concessions stand selling drinks and candy.

Booker default password: 2000
Concession Worker default password: 1000

# Members:
Customers who have an account are members. They accumulate points for purchases made. They can use points to buy movie tickets or spend at the concessions stand.

# Login (Manager)
Welcome to the directory page! Please enter whether you are a manager or employee.
    Enter "manager"

Please enter password
    Enter "whoismanager" for manager

# Login (Employee)
Welcome to the directory page! Please enter whether you are a manager or employee.
    Enter "employee"

Welcome Employee, enter 1 for Booker or 2 for Concession staff
    Enter "1" for Booker
    Enter "2" for Concession staff

Please enter your name
    Enter the name(userName) as entered when manager creates the employee.

Please enter pin
    Enter "2000" for Booker
    Enter "1000" for Concession staff# CS-OOP-Final-project-
