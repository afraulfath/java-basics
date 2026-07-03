public class overloading {
    public static void main(String[] args) {
        fun(87);
        fun("Afra");
        sum(17,12);
    }
    static void sum(int a, int b){
        System.out.println(a+b);
    }
    static void fun(int a){
        System.out.println("first one");
        System.out.println(a);
    }
    static void fun(String name){
        System.out.println("second one");
        System.out.println(name);
    }

}