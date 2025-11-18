## Friend Enock Assignment Scaffold

- **Student name:** Friend Enock  
- **Student ID:** 26592

### Project layout

- `src/enock26592` is the root package named with the student ID.
- Sub-packages `q1` … `q6` map directly to each assignment question.
- Each `QiSolution` class prints a placeholder answer that is concatenated with the student ID before output, satisfying the required format.
- `StudentInfo` centralizes the student name/ID to avoid duplication.

### Next steps

Replace the placeholder text inside each `QiSolution` with the real solution logic for that question, keeping the call to `StudentInfo.appendId(...)` so every output still ends with `26592`.
