import java.util.*;

public class nigg {
    int a = 1;
    nigg(){
        this(10);
        System.out.println("inside default const");
    }
    nigg(int a){
        this.a = a;
        System.out.println("inside para const");
    }
    nigg(nigg obj){
        this.a = obj.a;
        System.out.println("inside copy const");
    }
    public static void main(String[] args) {
        nigg ob = new nigg();
        nigg obnew = new nigg(ob);
        System.out.println(obnew.a);
    }
}
