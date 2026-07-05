
public class index {
    public static void main(String[] args) {
        int a=10;
        String name ="Afra";
        //syntax
        // datatype[] variablename=new datatype[size];
        // store 5 roll numbers:
        int[] rollno=new int[5];
        //or directly;
       // int[]  reno2={10,60,87,54,43};
       int[] ros;// declaration of array ros is getting defined in the stack
       ros= new int[5];//actually here object is being created in the memory(heap)
        System.out.println(ros[1]);
        String[] arr1 =new String[4];
        System.err.println(arr1[0]);
         
    }
}
