// import java.util.*;
// class test1 {
//     public static void main(String[] args) {
        
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter size:");
//         int size = sc.nextInt();
//         int Marks[] = new int[size];
//         System.out.println("enter values:");
//         for(int i=0; i<size; i++){
//             Marks[i]=sc.nextInt();
//         }
//         int Max;
//         Max = Marks[0];
//         for(int i=0; i<size; i++){
//             if(Marks[i]>Max){
//                 Max=Marks[i];
//             }
//         }
//         int least;
//         least = Marks[0];
//         for(int i=0; i<size; i++){
//             if(Marks[i]<least){
//                 least=Marks[i];
//             }
//         }

//         int secondMax = least;
//         for(int i=0; i<size; i++){
//             if(Marks[i] > secondMax && Marks[i] < Max){
//                 secondMax = Marks[i];
//             }
//         }
//         System.out.println(secondMax);

//     }
// }




// import java.util.*;
// class test1 {
//     public static void main(String[] args) {
        
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter n:");
//         int n = sc.nextInt();
//     }}







    import java.util.*;
    class test1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("enter n:");
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){
            
            for(int j=1; j<=n-i; j++){
                 System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                 System.out.print("*");
            }
            for(int j=1; j<=i-1; j++){
                System.out.print("*");
            }
            System.out.println();
            }

            for(int i=n; i>=1; i--){
            
            for(int j=1; j<=n-i; j++){
                 System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                 System.out.print("*");
            }
            for(int j=1; j<=i-1; j++){
                System.out.print("*");
            }
            System.out.println();
            }
        }
    }

    
    

