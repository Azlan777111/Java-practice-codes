class basicjava11{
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
        basicjava11 rect = new basicjava11();
        rect.getData(20,12);
        a = rect.Area();
        System.out.print("area = " + a);
    }
}
