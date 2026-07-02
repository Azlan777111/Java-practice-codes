class abc {
    public void display() {
        System.out.println("display abc");
    }

    public void abcf() {
        System.out.println("abc of abc");
    }
}

class xyz extends abc {
    public void display() {
        System.out.println("display xyz");
    }

    public void xyzf() {
        System.out.println("xyz of xyz");
    }
}

class testdmd {
    public static void main(String[] args) {
        abc obj = new xyz();
        obj.display();
        obj.abcf();
    }
}