interface A {
    final double PLANCK = 6.626;
}
interface B {
    default void PLANCK(){
        System.out.println("I AM PLANCKS CONSTANT");
    }
}
public class Duck implements A, B {
    public void PLANCK() {
        B.super.PLANCK();
        System.out.println("im in A: "+ A.PLANCK);
    }
    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.PLANCK();
    }
}
