import java.util.*;

class Person {
    String name;
    int age;

    void describe() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person {
    int empId;
    String department;

    void describe() {
        super.describe();
        System.out.println("empID: " + empId);
        System.out.println("department: " + department);
    }
}

class Manager extends Employee {
    int teamSize;

    void describe() {
        super.describe();
        System.out.println("Team Size: " + teamSize);
    }
}

public class test2 {    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Manager m = new Manager();

        m.name = sc.nextLine();
        m.age = sc.nextInt();
        m.empId = sc.nextInt();
        sc.nextLine();
        m.department = sc.nextLine();
        m.teamSize = sc.nextInt();

        Person p = m;
        p.describe();
    }
}









// import java.util.*;
// interface Taxable {
//     double calculatetax();
// }
// class SalariedPerson implements Taxable {
//     double salary;

//     SalariedPerson(double salary) {
//         this.salary = salary;
//     }
//     public double calculatetax() {
//         if(salary > 50000)
//             return salary * 0.10;
//         else
//             return salary * 0.05;
//     }
// }
// class BusinessOwner implements Taxable {
//     double profit;

//     BusinessOwner(double profit) {
//         this.profit = profit;
//     }
//     public double calculatetax() {
//         if(profit > 100000)
//             return profit * 0.15;
//         else
//             return profit * 0.08;
//     }
// }
// public class test2 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         Taxable[] arr = new Taxable[2];
//         arr[0] = new SalariedPerson(sc.nextDouble());
//         arr[1] = new BusinessOwner(sc.nextDouble());
//         for(Taxable t : arr) {
//             System.out.println("Tax: " + t.calculatetax());
//         }
//     }
// }