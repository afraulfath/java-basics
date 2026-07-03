public class Shadowing {
    static int x=90;
    public static void main(String[] args) {
        System.out.println("x in main: "+x);//90
        fun();
        // shadowing the static variable x
        // scope will being when value is initialised 
        int x= 40;
        System.out.println(x);//40
        
    }
    static void fun(){
        System.out.println(x);
    }
}
