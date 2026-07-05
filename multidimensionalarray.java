import java.util.Scanner;
public class multidimensionalarray {
    public static void main(String[] args) {
        /*
        
          1 2 3
          4 5 6
          7 8 9
        */
       //2D arrays
       Scanner sc=new Scanner(System.in);
       int [][] arr2D={
        {1,2,3},//0th index
        {4,5},//1st index
        {7,8,9,5}// 2nd index-> arr2D[2]={7,8,9,5}
       };
       int[][] arr = new int[3][2];
       System.out.println(arr.length);// no of rows

       //input
     for(int row =0;row<arr.length;row++){
        // for each col in every row
        for(int col=0;col<arr[row].length;col++){
            arr[row][col]=sc.nextInt();
        }
     }
     // arr[i]=sc.nextInt();
       }

        
    }

