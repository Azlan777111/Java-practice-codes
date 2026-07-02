import java.lang.ref.WeakReference;
class garb1{
    public static void main(String[] args) {
        String str = new String("Hello");
        WeakReference<String> wr = new WeakReference<>(str);
        str = null;
        System.gc();

        if(wr.get() == null){
            System.out.println("object is collected");
        }
        else{
            System.out.println("not collected");
        }
    }
}