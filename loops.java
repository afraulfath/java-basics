import java.util.Scanner;
public class loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
       /*  for (int i = 1; i <= n; i+=2) {
           System.out.print(i+" ");
        }
           */
       /*  int num=1;
        while(num<=5){
            System.out.print(num+" ");
            num++;
        }
            */
           
        do{
             System.out.print(n+" ");
        }  
        while(n>=5);
    }
}
