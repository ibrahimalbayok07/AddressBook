# 📒 Address Book — my first Java project

A console application to store, search and delete contacts.
It is the **first program I wrote** while learning Java. The commit history shows how it grew,
from a first working version to a cleaner one with extra features.

## Features

- Add contacts with a name, a type (Family / Personal / Work / Other) and one or more phone numbers.
- Duplicate numbers are rejected.
- **Search by name:**
  - finds every name that contains the text (`ah` → *Ahmad*, *Sarah*)
  - also finds **similar spellings** (`mohamed` → *Mohamad*, *Mohammed*)
- **Search by number** (exact match).
- **Delete by name:**
  - removes every exact match
  - reports how many were deleted
- **Delete by number:**
  - removes the whole contact, or just that number when the contact has several
- Show all contacts as `(name, type, number1 / number2)`.
- Input checks:
  - letters at the menu don't crash the program
  - phone numbers must be digits
  - an unknown type becomes *Other*, with a note to the user

## Example run

```
Enter the name:            Mohamad Ali
Enter the number:          0599111
Choose the type:           work
Add another number? (y/n)  y
Enter the number:          0599222
<<< Added Successfully >>> (Mohamad Ali, Work, 0599111 / 0599222)

Enter the name:            mohamed
--- Search Results ---
(Mohamad Ali, Work, 0599111 / 0599222)   <- similar name
(Mohammed Saleh, Other, +970599444)      <- similar name
```

## How to run

Requires Java 8 or newer.

```bash
cd src
javac AddressBook.java
java AddressBook
```

## How it grew (see the commits)

| Version | What changed |
|---|---|
| **1 — First version** | My original code: menu, parallel arrays for name / number / type, add, search, delete with element shifting, show all. |
| **2 — Bug fixes** | Typing letters at the menu no longer crashes the program. Fixed a wrong "0 records deleted" message, kept names in their original case, fixed spelling. |
| **3 — Bonus features** | Several numbers per contact (2D array), similar-name search with the edit-distance algorithm, number validation, and code split into methods. |

Version 1 is my own work. For versions 2 and 3 I used AI tools (Claude) as a learning aid: to find bugs,
to learn the edit-distance algorithm, and to see how to split the code into methods.

## What I learned

- **Arrays and loops:** keeping related data in parallel arrays, and searching through them.
- **Deleting from an array:** shifting every element after the deleted one, one step to the left.
  I don't increase `i` after a deletion, because a new element moves into the same position.
- **Scanner pitfalls:**
  - `nextInt()` leaves the Enter key in the buffer, so the next `nextLine()` reads an empty line.
  - Reading the whole line and converting it with `Integer.parseInt` inside `try/catch` fixes this, and stops crashes on wrong input.
- **2D arrays:** `numbers[i][k]` holds the k-th number of contact i.
- **Methods:** splitting one long `main` into small methods with clear names makes the code easier to read and change.
- **Edit distance (Levenshtein):** a dynamic-programming algorithm that counts how many letter changes turn one word into another.

## Next steps

- Rewrite it with a `Contact` class and an `ArrayList` instead of parallel arrays.
- Save contacts to a file so they are kept between runs.

## Author

**Ibrahim Albayok** — learning software development, Gaza, Palestine.
