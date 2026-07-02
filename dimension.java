public class dimension {
   int x,y,z;
   dimension(int x, int y){
        this.x = x;
        this.y = y;
    } 
   dimension(int x, int y, int z){
        this.x = x;
        this.y = y;
        this.z = z;
    }
    void calc2d(){
        int v = x*y;
        System.out.println("area = " + v);
    }
    void calc3d(){
        int v = x*y*z;
        System.out.println("volume = " + v);
    }
    public static void main(String[] args) {
        dimension f = new dimension(2, 3, 4);
        f.calc3d ();
    }
}
