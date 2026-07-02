import java.lang.ref.WeakReference;
public class garbage {
    public static void main(String[] args) {
        String str = new String("hello");
        WeakReference<String> wf = new WeakReference<>(str);
        str = null;
        System.gc();
        if(wf.get() == null){
            System.out.println("garbage collected");
        }
    }
}
