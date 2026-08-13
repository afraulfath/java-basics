public class OrderAgnoticBS {
    public static void main(String[] args){
        int[] arr={90,76,65,54,43,32,21};
        int target=65;
        int ans=orderAgnoticBS(arr, target);
        System.out.println(ans);
    }
    static int orderAgnoticBS(int[] arr, int target){
         int s=0;
        int e=arr.length-1;
        boolean isAsc=arr[s]<arr[e];
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(isAsc){

            if(arr[mid]>target)
                e=mid-1;
            
            else{
                s=mid+1;        
                }
            }
            else{
            if(arr[mid]<target)
                e=mid-1;
            
            else{
                s=mid+1;        
                }
            }
            }

        return -1;
    }
}
