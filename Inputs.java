import java.util.Arrays;
import java.util.Scanner;
public class Inputs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr=new int[5];
        arr[0]=23;
        arr[1]=54;
        arr[2]=20;
        arr[3]=143;
        arr[4]=90;
        System.out.println(Arrays.toString(arr));
        System.out.println(arr[3]);
        // Input using for loop;
        for(int i=0;i<arr.length ;i++){
            arr[i]=sc.nextInt();
        }
        // printing the arr
        for(int i=0;i<arr.length ;i++){
            System.out.print(arr[i]+" ");
        }
        // for each loop
        for(int num:arr){// for every ele in array print the ele
            System.out.println(num+" ");// here num represents element of the array
        }
       // System.out.println(arr[5]);//index out of bound error ;
       String[] str = new String[4];
       for(int i=0;i<str.length;i++){
        str[i]=sc.next();
       }
       System.out.println(Arrays.toString(str));
       //modify
       str[2]="Afra";
        System.out.println(Arrays.toString(str));

    }
}
