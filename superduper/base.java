class parent{
    public void calc(int a, int b) {
        System.out.println("calc = " + (a+b));
    }
}

class base extends parent {
    public void calc(int a, int b) {
        System.out.println("multiply = " + (a*b));
    }

    public static void main(String[] args) {
        base ob = new base();
        ob.calc(10, 3);
    }
}
