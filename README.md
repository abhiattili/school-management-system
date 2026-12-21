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
