import java.util.Scanner;

public class calculator {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       int ans =0;
       //taking input from user till user press X or x
       while(true){
        System .out.println("Enter the operation you want to perform: ");
        char op =sc.next().trim().charAt(0);
        if(op == '+'|| op =='-'|| op =='*'|| op =='/'||op=='%'){
           //input 2 num
           System.out.println("Enter 2 numbers: ");
           int num1=sc.nextInt();
           int num2 = sc.nextInt();
           if(op=='+'){
            ans = num1 + num2;
           }
           else if(op=='-'){
            ans = num1 - num2;
           }
           else if(op=='*'){
            ans = num1 * num2;
           }
           else if(op=='/'){
            
            if(num2!=0){
                ans = num1 / num2;
            }
           }
           else if(op=='%'){
            ans = num1 % num2;
           }
        }
        else if(op=='x'||op=='X'){
            break;
        }
        else{
            System.out.println("Invalid operation");
        }
        System.out.println(ans);
       }
       
    }
}
