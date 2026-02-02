// import java.util.*;

// public class first {
//     public static void main(String args[]) {
       
//         Scanner sc = new Scanner(System.in);
//         float rad = sc.nextFloat();
        
//          float area = 3.14f *rad *rad;
//          System.out.println(area);


       

//     }
    
// }



// import java.util.*;

// public class first{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int income = sc.nextInt();
//         int tax;
//         if (income < 500000){
//             tax = 0;
        
//         }
//         else if (income >= 500000 && income < 1000000) {
//             tax = (int) (income * 0.2);
        
            

//         }
//         else {
//             tax = (int) (income * 0.3);

//         }
//          System.out.print("the tax is:" +  tax);


//     }}



 import java.util.*;

 public class first{
     public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
    //    int a = 1;
    //    int b = 3;
    //    int c = 6;

    //    if ((a>b) && (a>c)){
    //     System.out.println("A");
    //    }

    //    else if (b>c) {
    //     System.out.println("B");
    //    }

    //    else {
    //     System.out.println("C");
    //    }



//ternary operator
// int num = 4;
//  String type=((num%2) == 0) ? "even" : "odd";
//  System.out.println(type);


// int marks = 35;
// String type=(marks >=33) ? "pass" : "not pass";
// System.out.println(type);

int a = sc.nextInt();
int b = sc.nextInt();
char operator = sc.next().charAt(0);


switch(operator) {
    case '+' :System.out.println(a+b);
    break;
    case '-' : System.out.println(a-b);
    break;
    case '*' : System.out.println(a*b);
    break;
    case '/' : System.out.println(a/b);
    break;
    case '%' : System.out.println(a%b);
    break; 
    default : System.out.println("wrong operatoriiiii");
}
}
}