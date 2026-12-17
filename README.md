# Valid Parentheses – Java DSA

## 📌 Problem Statement

Given a string containing three types of brackets: `()`, `{}`, and `[]`, determine whether the input string has valid parentheses.

A string is considered valid if:

1. Every opening bracket has a corresponding closing bracket of the same type.
2. Brackets are closed in the correct order.
3. Every closing bracket has a matching opening bracket.

## 💡 Examples

| Input | Output |
|---|---|
| `{[()]}` | Valid |
| `{[(])}` | Invalid |
| `(((` | Invalid |
| `(){}[]` | Valid |
| `([{}])` | Valid |

## 🚀 Approach – Stack Using Array

I solved this problem by implementing the Stack data structure using a character array.

### Working Logic

1. Create a character array to act as a stack.
2. Traverse the input string character by character.
3. Push every opening bracket into the stack.
4. For every closing bracket, check whether the stack is empty.
5. Pop the top element and compare it with the closing bracket.
6. If brackets do not match, return `false`.
7. Finally, check whether the stack is empty.

If the stack is empty, the parentheses are valid; otherwise, they are invalid.

## 🛠️ Technologies Used

- Java
- Data Structures and Algorithms
- Stack
- Character Array

## ⏱️ Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| Time Complexity | O(n) | Traverses the string once. |
| Space Complexity | O(n) | Uses an array as a stack. |

## 🚫 Restrictions

- No built-in Stack class.
- No Collections Framework.
- No built-in matching functions.
- Implemented using a custom method.
- Stack implemented manually using a character array.

## 📂 Project Structure

```text
ValidParantehsis/
│
├── ValidParentheses.java
└── README.md
```

## ▶️ How to Run

1. Clone this repository:

```bash
git clone https://github.com/keshav-144/ValidParantehsis.git
```

2. Navigate to the project folder:

```bash
cd ValidParantehsis
```

3. Compile the Java file:

```bash
javac ValidParentheses.java
```

4. Run the program:

```bash
java ValidParentheses
```

## 🎯 Learning Objective

This problem helped me understand:

- Stack data structure.
- LIFO (Last In First Out) principle.
- Character array implementation.
- Bracket matching logic.
- Time and space complexity analysis.

---

**Language:** Java

**Category:** Data Structures and Algorithms

**Topic:** Stack

**Purpose:** Java DSA Practice and Interview Preparation


