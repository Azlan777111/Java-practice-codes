interface bank {
    float rateofinterest();
}
class sbi implements bank{
    public float rateofinterest(){
        return 221.3f;
    }
}
class boi implements bank{
    public float rateofinterest(){
        return 1.3f;
    }
}
public class banksin {
    public static void main(String[] args) {
        bank ob = new sbi();
        float s = ob.rateofinterest();
        System.out.println(s);
    }
}
