import java.util.Scanner;
public class inputs {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter some input:");
        String input = sc.nextLine();
        System.out.println("You entered: " + input);
        System.out.println(sc.nextInt());
    }
}
