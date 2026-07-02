import java.util.Scanner;
public class method{
    public static void main(String[] args){
       int ans= sum2();
        System.out.println("The sum is: " + ans);
        sum();
        int ans2 = sum3(90,100);
        System.err.println("The sum of 90 and 100 is: " + ans2);
    }
    /*
    access modifier return type name(){
    // body
    return statement;
    }
    */
   //pass the value of numbers 
   static int sum3(int a , int b){
    int sum = a+b;
    return sum;
   }
   static int sum2(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number 1: ");
    int a= sc.nextInt();
    System.out.println("Enter number 2: ");
    int b= sc.nextInt();
    int sum =a+b;
    return sum;
   }
   static void sum(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number 1: ");
    int a= sc.nextInt();
    System.out.println("Enter number 2: ");
    int b= sc.nextInt();
    int sum =a+b;
    System.out.println("The sum of number="+sum);

   }
}