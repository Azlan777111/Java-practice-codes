public class arraycopy {
    public static void main(String[] args) {
        String s = new String("im (ice) man");
        System.out.println(
            s.substring(s.indexOf('(') + 1, s.indexOf(')'))
        );
    }
}
