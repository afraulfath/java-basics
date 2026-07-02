import java.util.Scanner;

public class nestedswitch {
    private static int empid;

    public static void main(String[] args){
      Scanner sc =new Scanner(System.in);
    empid = sc.nextInt();
    String departiment = sc.next();
    switch(empid){
        case 1:
            System.out.println("Afra ulfath");
            break;
        case 2:
            System.out.println("Another employee");
            break;
        case 3:
            System.out.println("SRK");
            break;
        case 4:
            switch(departiment){
                case "IT" -> System.out.println("IT department");
                case "HR" -> System.out.println("HR department");
                default -> System.out.println("Please enter a valid department name");
            }

        default:  
            System.out.println("Please enter a valid employee id");          
            }

    }
}
    

