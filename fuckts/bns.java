public class bns {
    public static void main(String[] args) {
        int arr[] = {1,3,5,6,7,9,13,55,334,7643,45656,342234};
        int l = arr.length;
        int target = 13;
        int low = 0, high = l-1;
        while(low < high){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                System.out.println("target found at pos " + (mid+1));
                break;
            }
            else if(arr[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid -1;
            }
        }
    }
}