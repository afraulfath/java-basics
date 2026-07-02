import java.util.Scanner;
public class temp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter temp");
        float temc=sc.nextFloat();
        float temf=(temc*9/5)+32;
        System.out.println("The temp in fahrenheit is: " + temf);
    }
}
