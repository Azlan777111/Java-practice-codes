import java.lang.ref.WeakReference;
public class dominion {
    public static void main(String[] args) {
        String str = new String("burning inferno");
        WeakReference<String> wr = new WeakReference<String>(str);

        str = null;
        System.gc();

        if(wr.get() == null){
            System.out.println("garbage collected");
        }
    }
}
