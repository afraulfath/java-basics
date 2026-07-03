import java.util.Arrays;
public class variableArgs {
    public static void main(String[] args) {
        fun(1, 2, 3, 4, 5,90);
        multiple(2,5,"hello","world");
        demo(1, 2, 3, 4, 5);
    }
    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }
    static void multiple(int a , int b, String ...v){
      
        System.out.println(a);
        System.out.println(Arrays.toString(v));
    }
    static void fun(int ...v){
        

            System.out.println(Arrays.toString(v));
        }
    }

