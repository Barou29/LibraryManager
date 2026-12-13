
# Library Manager

**Name:** Raven Kyle Antonio I. Baunsit  
**Section:** G8

## Description
Library Manager is a desktop application built with Java Swing that helps a user keep track of a personal collection of books and magazines. Items are shown in a table, and the user can add, edit, delete, search, and borrow or return them through a simple form and button interface. The project applies object-oriented principles (abstraction, inheritance, encapsulation, polymorphism, and interfaces) and keeps the data handling in a separate `Library` class from the GUI.

## Features
- View all items in a table with title, author, year, genre, and status
- Add a book using a form (text fields for title, author, and year; a drop-down for genre)
- Edit or delete the selected book (deleting asks for confirmation)
- Search by title or author, with a Clear button to show all items again
- Borrow and return items, asking for the borrower's name when borrowing
- Status column shows "Available" or "Borrowed (name)"
- Double-click a row to see the item's full details
- Input validation with error messages: title and author cannot be empty, and the year must be a whole number between 1450 and the current year
- Includes both books and magazines, which can be borrowed and returned

## How to Run
1. Install JDK 17 or newer and IntelliJ IDEA.
2. Clone or download the repository and open the project folder in IntelliJ IDEA.
3. Make sure the project SDK is set to JDK 17 or newer (File > Project Structure).
4. Open `src/com/library/Main.java` and click the green Run button next to `main` (or press Shift+F10).
5. The Library Manager window will open, centered on the screen.
   
# Screenshoot
<img width="1155" height="743" alt="d771537b-4884-4ea8-b12c-cf634ea6bc01" src="https://github.com/user-attachments/assets/b167add6-7815-41a7-bf31-82947a983028" />

# Class Diagram
<img width="612" height="912" alt="LibraryManagerBaunsit drawio (1)" src="https://github.com/user-attachments/assets/0e054623-a8f1-4e63-bd10-7eafc7c6ca9f" />

Honestly, making this Library Management System was not easy for me. I had a hard time understanding how the different parts of the code work together, especially when using inheritance and polymorphism. Sometimes, I would look at my code and get confused about what was happening. I also struggled with fixing errors and making sure that the borrow and return functions worked properly. There were times when I had to go back and check my code several times just to understand my mistakes.

Even though I struggled, I learned a lot while making this project. I slowly understood that OOP helps organize the code and makes it easier to work with. I also learned how the four OOP principles are actually used in a program.

For **encapsulation**, I used private variables in my LibraryItem, Book, and Magazine classes. I used getters and setters to access and change their values. I also added conditions to prevent users from entering invalid information.

For **inheritance**, I made LibraryItem the parent class of Book and Magazine. They share common information like ID, title, and year, so I did not need to write the same code again.

For **polymorphism**, I used the getDetails() method in both Book and Magazine. They have the same method name, but each one displays different information depending on the selected item.

For **abstraction**, I used the abstract LibraryItem class and the Borrowable interface. They provide methods that the other classes need to follow.

Overall, I cannot say that I fully understand everything yet, but this project helped me learn more about OOP. I realized that programming takes patience, especially when things do not work the way I expect. I still have a lot to improve, but at least I understand these concepts better than before.
