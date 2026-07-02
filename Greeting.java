import java.util.Scanner;
public class Greeting {
    public static void main(String[] args){
          welcome();
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter your name: ");
          String name = sc.nextLine();
          String personalised = myGreet(name);
          System.out.println(personalised);
    }
    static String myGreet(String name){
        String msg ="Hello"+ name ;
        return msg;
    }
    static void welcome(){
        System.out.println("Welcome to Java Programming");
    }
}
