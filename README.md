# school-management-system Overview

A console program for managing a school's students, teachers, and courses, written in Java

Written for CMSC133

## How to use it

- Add students, teachers, and courses (regular, online, or in-person)
- Enroll students in courses and drop them again (has course size limits)
- Assign teacher to course
- Add grades to students and see the average
- Remove students and courses (everything linked to them is updated)
- Save everything to a file and load it back later

## Class Structure

Enrollable (Interface)

  -> implemented by: 
  
  Course

  -> extended by: OnlineCourse, InPersonCourse

Person

  -> extended by: Student, Teacher

SchoolManager: contains list of students, teachers, and courses
Main: Console menu

## How To Run
1. Open the project in Eclipse ('SchoolManagementSystem' folder)
2. Right click 'src/school/Main.java' and click Run as > Java Application
3. Click in the Console tab and type a menu number.


### Menu
| Option | Action |
| --- | --- |
| 1 | Add a student |
| 2 | Add a teacher |
| 3 | Add a course (regular, online or in-person) |
| 4 | List students |
| 5 | List teachers |
| 6 | List courses |
| 7 | Enroll a student in a course |
| 8 | Drop a student from a course |
| 9 | Assign a teacher to a course |
| 10 | Remove a student |
| 11 | Remove a course |
| 12 | Add a grade to a student |
| 13 | Show a student's average grade |
| 14 | Save data to a file |
| 15 | Load data from a file |
| 0 | Quit |

Saved files will go in project folder unless given full path

Loading will replace data in the program currently

## Limitations

- Loading a file that isn't a saved school file clears current data, and corrupt save file can crash program.
- Names, subjects, course names, and links can't have commas.
- No option to remove teacher.

## Development history

1. Create project and Main class
2. Add Enrollable Interface and Person Superclass
3. Move classes to school package and add Person tests
4. ReleaseTests testing edge cases and input validation in Person
5. Add Course Skeleton, and Add Student and Teacher classes + tests
6. Add Course class functionality with tests
7. Add OnlineCourse and InPersonCourse with tests
8. Add SchoolManager with tests
9. Create menu in main
10. Add file saving and loading to Main and SchoolManager

## Proposal

For my final project I’m going to make a school management system. It’ll let people manage the
students and teachers, and online courses and in person courses. The students and teachers
will inherit from a person class, sharing fields like name, age, id. It would be distinguished by
student having gradeLevel, grades, and list of enrolledCourses, and teacher would have
subject, and list of assignedCourses. Courses would share an enrolledStudents, averageGrade,
className, and would be distinguished by meetingLink, and classroom. I would make an
interface called Enrollable, which would outline methods for returning true if a person was able
to be added to a class, and false if not, as well as for if a person is able to be removed from a
class.

## Test Cases

| Input | Expected output | Actual output |
| --- | --- | --- |
| `new Person("", -5, 1)`, printed | `Unknown: Person #1, age 0` | `Unknown: Person #1, age 0` |
| `setName("")` on Abhi | `Abhi` | `Abhi` |
| `setAge(-1)` on Abhi (age 19) | `19` | `19` |
| New student with grade level 13 | `1` | `1` |
| `addGrade` with 101, -1, 100, 0 | `[100.0, 0.0]` | `[100.0, 0.0]` |
| Average grade of a student with no grades | `0.0` | `0.0` |
| `new Course("", 0)`: name, capacity | `Unknown, 30` | `Unknown, 30` |
| `canEnroll` for a second student when capacity is 1 | `false` | `false` |
| `new OnlineCourse("", 0, "")` in a `Course` variable: type, location | `Online, Unknown` | `Online, Unknown` |
| `addStudent` with id 1, twice | `true, false` | `true, false` |
| `addCourse` "Math", then "math" | `true, false` | `true, false` |
| `enrollStudent(1, "Math")`, twice | `true, false` | `true, false` |
| `removeCourse("Math")` with a student in it: result, student's course count | `true, 0` | `true, 0` |
| `loadFromFile("does_not_exist.txt")` | `false` | `false` |
| `saveToFile("")` | `false` | `false` |
| Save, then load, a school with 1 student, 1 teacher, 1 course | `true`, `School: 1 students, 1 teachers, 1 courses`, student still enrolled | `true, School: 1 students, 1 teachers, 1 courses, enrolled 1` |
| Menu: add a student with an id already in use | `That id is already in use.` | `That id is already in use.` |
| Menu: add grade 150 | `Grade must be between 0 and 100.` | `Grade must be between 0 and 100.` |
| Menu: type `hello` at a number prompt | `Please enter a whole number:` and asks again | `Please enter a whole number:` |

## Debugging Summary

Bug 1: Classes were in default package

Tests couldn't use classes from default package, so I moved everything to the school package. 

Learned to decide on packages before writing tests

Bug 2: Edge Cases for names and negative ages

Edge case tests printed the wrong values, a person with an empty name printed as: `Person #1: age 19` with a blank name, and someone age
-5 printed `age-5`

Fix: Now the constructor will take bad values and change the name to `Unknown`, a negative age becomes `0`,
and setters will fully ignore bad values.

Learned to cover a wider range of possible values when using constructors and setters.
