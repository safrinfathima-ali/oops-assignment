package ASSIGN01;

//Online Course Registration System (Compact Version)
class Course {
 String title;
 Course(String t) { title = t; }
 double price() { return 0; }   // polymorphic
 String summary() { return "Generic course"; }
}

class SelfPacedCourse extends Course {
 SelfPacedCourse(String t) { super(t); }
 double price() { return 3000; }
 String summary() { return "Self-paced, learn anytime."; }
}

class InstructorLedCourse extends Course {
 InstructorLedCourse(String t) { super(t); }
 double price() { return 5000; }
 String summary() { return "Instructor-led with live sessions."; }
}

class User {
 String name;
 User(String n) { name = n; }
 String dashboard() { return "Generic user"; }
}

class Student extends User {
 Student(String n) { super(n); }
 String dashboard() { return "Student Dashboard"; }
}

class Instructor extends User {
 Instructor(String n) { super(n); }
 String dashboard() { return "Instructor Dashboard"; }
}

public class Main {
 public static void main(String[] args) {
     // Polymorphism with Courses
     Course c1 = new SelfPacedCourse("Java Basics");
     Course c2 = new InstructorLedCourse("Advanced OOP");

     System.out.println(c1.title + " : " + c1.summary() + " Price = " + c1.price());
     System.out.println(c2.title + " : " + c2.summary() + " Price = " + c2.price());

     // Polymorphism with Users
     User u1 = new Student("Safrin");
     User u2 = new Instructor("Devi");

     System.out.println(u1.name + " -> " + u1.dashboard());
     System.out.println(u2.name + " -> " + u2.dashboard());
 }
}

