import java.util.ArrayList;
import java.util.Scanner;
public class ArrayListExample{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>(10);
        list.add(67);
        list.add(6);
        list.add(675);
        list.add(674);
        list.add(6744);
        list.add(673);
        list.add(5004);
        //list.contains(5004);
        //check the element is there in list or not
        System.out.println(list.contains(5004));
        System.out.println(list.contains(504));
        System.out.println(list);
        //update the element
        list.set(0,99);
        //remove the element
        list.remove(2);

        // we can add as many as we want
        System.out.println(list);
        //input
        for(int i=0;i<5;i++){
            list.add(sc.nextInt());
        }
        // get item at any index
        for(int i=0;i<5;i++){
            System.out.println(list.get(i));// pass index here ,list[index]syntax will not work here
        }

     

    }
}
