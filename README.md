# Student Result Processing System

A desktop GUI application built with **Java Swing** and **AWT** that calculates student totals, percentages, grades, CGPA, and pass/fail status across five subjects, and appends formatted report cards to a text file.

## Features

- **Student & Marks Input:** Captures student name, roll number, and marks (0–100) for 5 subjects.
- **Input Validation:** Checks for empty student details, out-of-range marks, and non-numeric inputs.
- **Grading & CGPA Calculation:**
  - Marks below `35` in any subject automatically set status to **FAIL** (`Grade: Fail`, `CGPA: 0`).
  - Passing percentage tiers:
    - `90%` and above: **A+** (`CGPA: 10`)
    - `80%` – `89.99%`: **A** (`CGPA: 9`)
    - `70%` – `79.99%`: **B** (`CGPA: 8`)
    - `60%` – `69.99%`: **C** (`CGPA: 7`)
    - `50%` – `59.99%`: **D** (`CGPA: 6`)
    - Below `50%` (with all subjects at least `35`): **E** (`CGPA: 5`)
- **Report Card Preview & Export:** Displays a formatted report card in the UI and appends it to `StudentReportCard.txt` when saved.

## Prerequisites

- **Java Development Kit (JDK)** 8 or higher installed and added to your `PATH`.

## Compile and Run

1. Open a terminal in the project directory:

   ```bash
   javac StudentResult.java
   java StudentResult
   ```

2. Enter student details and marks for all 5 subjects, click **Calculate Result**, then click **Save Report** to append the output to `StudentReportCard.txt`.

## Known Limitations

- **Rank** currently prints as `Not calculated` because multi-student records are not stored or compared.
- Editing marks after calculating sets `calculated = true` from the prior run unless recalculated.
- `StudentReportCard.txt` is written in the current working directory where `java StudentResult` is launched.