class acc{
    int a, b;
    acc(int a, int b){
        this.a = a;
        this.b = b;
    }
    public void show(){
        System.out.println("a, b: " + a + ", " + b);
    }
}

public class arob {
    public static void main(String[] args) {
        acc ob[] = new acc[2];

        ob[0] = new acc(100, 10000);
        ob[1] = new acc(0, 0);

        ob[0].show();
        ob[1].show();
    }
}
