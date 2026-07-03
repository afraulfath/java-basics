import java.util.Arrays;
public class ChangeValue {
    public static void main(String[] args) {
        int[] arr ={1,3,2,45,6};
        change(arr);
        System.out.println(Arrays.toString(arr));

}
        static void change(int[] nums){
              nums[0]=99;// if you change the value of the array element it will reflect in the main method because we are passing the reference of the array to the method
}
}
