import java.util.Scanner;
public class typecasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       // float num=sc.nextFloat();
       // System.out.println(num);
        int num1=(int)(9087.9876);
        System.out.println(num1);
        byte a=40;
        byte b=50;
        byte c=100;
        int d=a*b/c;
        System.out.println(d);
        int number='a';
        System.out.println(number);
        byte g=42;
        char h ='a';
        short e=1024;
        int i=50000;
        float f=5.67f;
        double j=0.1234;
        double result=(f*g)+(i/h)-(j*e);
        System.out.println((f*g)  +""+(i/h) +""+ (j*e));
        System.out.println(result);
    }
}
