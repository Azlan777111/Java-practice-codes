public class countobjs {
    static int counter = 0;
    countobjs(){
        counter++;
    }
    public static void main(String args[]){
    countobjs ob1 = new countobjs();
    countobjs ob2 = new countobjs();
    countobjs ob3 = new countobjs();
    countobjs ob4 = new countobjs();
    System.out.print(countobjs.counter);
    }
}
