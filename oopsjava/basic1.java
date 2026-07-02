package oopsjava;

class basic1{
    int l;
    int w;
    void getData(int x, int y){
        l = x;
        w = y;
    }
    int Area(){
        int area  = l*w;
        return area;
    }
    public static void main(String[] args){
        int a;
        basic1 rect = new basic1();
        rect.getData(20,12);
        a = rect.Area();
        System.out.print("area = " + a);
    }
}

