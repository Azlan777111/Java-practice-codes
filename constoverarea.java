public class constoverarea {
    constoverarea(double r){
        System.out.println(r * r * 3.141);
    }
    constoverarea(double h, double b){
        System.out.println(0.5* b * h);
    }
    public static void main(String[] args) {
        constoverarea obj = new constoverarea(100);
        constoverarea ob = new constoverarea(10, 20);
    }
}
