

public class the {
    void findmin(int[] arr){
        int min = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(min >= arr[i]){
                min = arr[i];
            }
        }
        System.err.println("min = " + min);
    }
    public static void main(String[] args) {
        int[] a = {2,5,2,36,7,2,1,5,6,3};
        the ob = new the();
        ob.findmin(a);
    }
}
