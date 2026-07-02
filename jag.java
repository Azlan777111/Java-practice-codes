public class jag {
    public static void main(String[] args) {
        int A[][] = new int[4][];

        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                A[i] = new int[i+1];
            }
        }

        for(int i = 0; i < 4; i++){
            for(int j = 0; j < A[i].length; j++){
                A[i][j] = i+1;
            }
        }

        System.out.println("jagged array: ");

        for(int i = 0; i < 4; i++){
            for(int j = 0; j < A[i].length; j++){
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

    }
}
