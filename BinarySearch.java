public class BinarySearch{
    public static void main(String[] args){
        int[] arr={ 3,4,8,9,24,57,89};
        int target=57;
        int ans=binarysearch(arr, target);
        System.out.println(ans);
    }
    static int binarysearch(int[] arr, int target){
        int s=0;
        int e=arr.length;
        while(s<e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]>target){
                e=mid-1;
            }
            else{
                s=mid+1;        
                }
            }
        return -1;
    }
}
