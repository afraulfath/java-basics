public class Scope {
    public static void main(String[] args){
        int a =10;
        int b=20;
        String name="Afra";
        // block scope: already initialised outside the block in the same function cant be initialised again but can be modifies  , values initialised in the block, will remain in block.
        {
            name="Ulfath";
            System.out.println(name);
             a =78; // reassing the original ref.
             System.out.println(a);
             int c=99;
        }
        int c=100; // this is valid because c was initialised outside the block
            System.out.println(name);
          System.out.println(a);
 // Scoping in loops: anything initialised inside the loop will remain in the loop and cant be accessed outside the loop
           for(int i=0;i<6;i++){
         System.out.println(i);
         a=10000; 
         System.out.println(a);

    }
    
    }
    //fuction scpoe : if a variable is declared inside a function, it can only be accessed within that function
    static void random(){
        int num =67;
        System.out.println(num);
    }
   
   
    
}
       
