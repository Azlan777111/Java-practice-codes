interface printable{
    void print();
}
class testinter implements printable{
    public void print(){
        System.out.println("hi");
    }
    public static void main(String[] args) {
        testinter ob = new testinter();
        ob.print();
    }
}