// abstract class Vehicle {
//     abstract void start();
// }
// class Car extends Vehicle {
//     void start() {
//         System.out.println("Car starts with key");
//     }
// }
// class Bike extends Vehicle {
//     void start() {
//         System.out.println("Bike starts with self start");
//     }
// }
// public class exp10 {
//     public static void main(String[] args) {

//         Vehicle v;
//         v = new Car();
//         v.start();

//         v = new Bike();
//         v.start();
//     }
// }







interface Payment {
    void pay(double amt);
}
class CreditCard implements Payment {

    public void pay(double amt) {
        System.out.println("Paid " + amt + " using Credit Card");
    }
}
class UPI implements Payment {

    public void pay(double amt) {
        System.out.println("Paid " + amt + " using UPI");
    }
}
public class exp10 {
    public static void main(String[] args) {

        Payment p;
        p = new CreditCard();
        p.pay(1000);

        p = new UPI();
        p.pay(500);
    }
}
