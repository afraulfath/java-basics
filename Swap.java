public class Swap {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        // Swapping using a temporary variable
        /*int temp = a;
        a = b;
        b = temp;
        */
       // no sawp take place because java is pass by value
        swap(a, b);
        System.out.println("After swapping: a = " + a + ", b = " + b);
        String name = "Afra";
        changeName(name);
        System.out.println("After changing name: " + name);
    }
    static void changeName(String name) {
        name = "ulfath";//crearing a new string object and assigning it to the local variable name
    }
    static void swap(int a, int b) {
        // this change will only be valid in this fuction scope only
        
        int temp = a;
        a = b;
        b = temp;
    }
}
