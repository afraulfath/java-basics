public class Max {
    public static void main(String[] args) {
        int[] arr={1,3,23,9,18,54,67,89,4,90};
        System.out.println(max(arr));
        System.out.println(maxrange(arr,1,3));

    }
    
    //range,work on edge cases here, like array being null
    static int maxrange(int[] arr,int start, int end){
        if(end>start){
            return -1;
        }
        if(arr == null){
            return -1;
        }
        int maxval=arr[start];
        for(int i=start;i<end;i++){
             if(arr[i]>maxval){
                 maxval=arr[i];

             }
        }
      return maxval;
    }
    //imagine arr is not empty
    static int max(int[] arr){
        if(arr.length==0){
            return -1;
        }
        int maxval=arr[0];
        for(int i=0;i<arr.length;i++){
             if(arr[i]>maxval){
                 maxval=arr[i];

             }
        }
      return maxval;
    }
}
