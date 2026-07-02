
class getarea{
    int len, width;
    void getdata(int x, int y){
        len = x;
        width = y;
    }
    int calc(){
        return len * width;
    }
}
public class prac1 {
    public static void main(String args[]){
        int area;
        getarea ga = new getarea();
        ga.getdata(1, 2);
        area = ga.calc();
        System.err.println(area);
    }
}
