A. Project Overview
This programm purpose is to help to manage courses and students data. 
It's goals is to let user to inut and output data, get specific information about students and courses.
To realise that, there is 3 classes, Main, Student and Course, Main is technical and essentional, other two is add-on.

B. Classes

Student Class

Fields:
  name (String) – full name
  id (int) – student ID
  majo` (String) – academic program
  gpa (double) – current GPA
  credits(int) – total earned credits

Constructor:
Accepts name, id, major
  Initializes gpa = 0.0 and credits = 0

Methods:
  Getters and setters 

  addCredits(int c)`– increases credits
  updateGPA(double newGPA) – sets GPA
  isHonors() true if GPA ≥ 3.5
  toString() returns student information

  Course Class

Fields
courseName — name of the course  
instructor — teacher name  
students[] — array of students  

Constructor
Accepts course name, instructor, and array size  

Methods:
addStudent(Student s, int index) adds a student to the course  
courseAverageGPA() calculates average GPA  
highestCreditStudent() finds student with most credits  
toString() — prints course info 





C. Instuction for run

method 1 is by InteliJ IDEA (look up on cite)
mehod 2 insall Java and Javac
 Open terminal in src/ folder  
Compile all files:
   javac Main.java
   java Main
   

D.Screenshots 
<img width="1920" height="1040" alt="test – Main java 22 12 2025 00_28_27" src="https://github.com/user-attachments/assets/2dd6b3e5-51d4-47eb-ad54-5e7b951c4d4f" />

E.
 I have learned about classes and objects and how to work with them in OOP languages as Java.
 I found challenging to implement mine ideas to code and figuring out that there must have been 3 different files for assigment.
 Benefits of encapsulation and OOP principles is that it is much comfortable to transmit objects from real life into digital form in OOP, rather then in POP.
 Also encapsulation makes posssible to set bounderies in ways we can interact with objects (private and public, inheritance, abstraction), that leads us to data protection, better flexability and control over data.































