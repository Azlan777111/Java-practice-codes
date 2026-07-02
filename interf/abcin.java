interface printable {
    abstract void printer();
}
interface showable {
    abstract void shower();
}
class abcin implements showable{
    public void printer(){
        System.out.println("im print man");
    }
    public void shower(){
        System.out.println("im show man");
    }
    public static void main(String[] args) {
        abcin ob = new abcin();
        ob.printer();
        ob.shower();
    }
}