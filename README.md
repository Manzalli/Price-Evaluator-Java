# Price Evaluator 🚀
A robust Java console application designed to evaluate product prices while ensuring complete data integrity through advanced input validation.

## 📌 Features
* **Object-Oriented Programming (OOP):** Uses a Product class to manage data and logic.
* **Input Shielding (Validation):**
    * Prevents crashes if the user types text instead of numbers for prices.
    * Validates menu choices to accept only specific commands (y or n).
* **Dynamic Loop:** Allows multiple evaluations in a single session without restarting the program.

## 🛠️ How it Works
The program follows a strict validation flow to prevent common Scanner errors in Java:

* **Product Name:** Captured via `nextLine()`.
* **Price Shielding:** A `while` loop checks `hasNextDouble()`. If invalid, it clears the buffer and prompts the user again.
* **Buffer Management:** Uses `nextLine()` after numeric inputs to prevent "ghost" inputs in the next loop iteration.
* **Choice Shielding:** A logical gate `(!choice && !choice)` ensures the program only proceeds with valid 'yes' or 'no' answers.

## 📸 Demo
Here is the program in action, handling invalid inputs and navigating through multiple products:

![Terminal](terminal.png)

## 💻 Tech Stack
* **Language:** Java
* **API:** java.util.Scanner