// class Student {
//     int r;
//     String n;
//     double m;

//     void displayDetails() {
//         System.out.println("Roll No: " + r);
//         System.out.println("Name: " + n);
//         System.out.println("Marks: " + m);
//     }
// }
// public class exp7 {
//     public static void main(String[] args) {

//         Student s1 = new Student();
//         s1.r = 1;
//         s1.n = "Aastha";
//         s1.m = 88;

//         Student s2 = new Student();
//         s2.r = 2;
//         s2.n = "Riya";
//         s2.m = 92;

//         s1.displayDetails();
//         System.out.println();
//         s2.displayDetails();
//     }
// }






class BankAccount {

    int acc;
    double bal;
    void deposit(double amt) {
        bal = bal + amt;
        System.out.println("Deposited: " + amt);
    }
    void withdraw(double amt) {
        if (amt <= bal) {
            bal = bal - amt;
            System.out.println("Withdrawn: " + amt);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    void displayBalance() {
        System.out.println("Balance: " + bal);
    }
}

public class exp7 {
    public static void main(String[] args) {

        BankAccount b = new BankAccount();
        b.acc = 101;
        b.bal = 5000;

        System.out.println("Initial Balance: " + b.bal);

        b.deposit(1000);
        b.withdraw(2000);
        b.displayBalance();
    }
}
