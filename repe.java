import java.util.Scanner;
public class repe {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        int count=0;
        while(num>0) {
            int rem=num%10;
            num/=10;
            if(rem==7){
                count++;
            }
        }
        System.out.println(count);
    }
}
