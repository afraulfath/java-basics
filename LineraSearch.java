public class LineraSearch {
    public static void main(String[] args) {
        int[] nums={23,45,1,2,8,19,-3,16,-11,28};
        int target=19;
        int ans=linear(nums,target);
        int ans2=linear2(nums,target);
        boolean ans3=linear3(nums,target);
        System.out.println(ans);
        System.out.println(ans2);
        System.out.println(ans3);
    
    }
     static boolean linear3(int arr[], int target){
        if(arr.length==0){
            return false;
        }
        for (int element : arr) {
            if(element==target){
                return true;
            }
                 }
        return false;
    }
    //sreach the target and return the element
    static int linear2(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }
        for (int element : arr) {
            if(element==target){
                return element;
            }
        }
        return  Integer.MAX_VALUE;
    }
    //search the array:return the index if item found
    //otherwise item not found
    static int linear(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }
        //runfor loop 
        for (int index=0;index<arr.length;index++){
            int element=arr[index];
            if(element==target){
                return index;
            }
        }
        // this line will execute if none of the return statement 
        return -1;
            
        }
    }

