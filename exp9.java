// class Person {

//     String n;
//     int age;
//     void showPerson() {
//         System.out.println("Name: " + n);
//         System.out.println("Age: " + age);
//     }
// }
// class Student extends Person {
//     int r;
//     double m;
//     void showStudent() {
//         showPerson();
//         System.out.println("Roll No: " + r);
//         System.out.println("Marks: " + m);
//     }
// }
// public class exp9 {

//     public static void main(String[] args) {

//         Student s = new Student();
//         s.n = "Aastha";
//         s.age = 19;
//         s.r = 10;
//         s.m = 85;
//         s.showStudent();
//     }
// }






class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }
}
class Circle extends Shape {

    void draw() {
        System.out.println("Drawing circle");
    }
}
class Rectangle extends Shape {

    void draw() {
        System.out.println("Drawing rectangle");
    }
}
public class exp9 {
        public static void main(String[] args) {

        Shape s;
        s = new Circle();
        s.draw();

        s = new Rectangle();
        s.draw();
    }
}

