// class Area {

//     double area(double s) {
//         return s * s;
//     }
//     double area(double l, double b) {
//         return l * b;
//     }
//     double area(float r) {
//         return 3.14 * r * r;
//     }
// }
// public class exp8 {

//     public static void main(String[] args) {

//         Area a = new Area();

//         System.out.println("Square Area: " + a.area(5));
//         System.out.println("Rectangle Area: " + a.area(4, 6));
//         System.out.println("Circle Area: " + a.area(3f));
//     }
// }




class Employee {
    String n;
    double sal;

    Employee() {
        n = "Unknown";
        sal = 0;
    }
    Employee(String name, double s) {
        n = name;
        sal = s;
    }
    void display() {
        System.out.println("Name: " + n);
        System.out.println("Salary: " + sal);
    }
}
public class exp8 {

    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee("Aastha", 50000);

        e1.display();
        System.out.println();
        e2.display();
    }
}
