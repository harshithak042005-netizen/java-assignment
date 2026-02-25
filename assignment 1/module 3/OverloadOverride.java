class Test {
    // This is method overloading
    void display(int a) {
        System.out.println("Number: " + a);
    }
    
    void display(String s) {
        System.out.println("Text: " + s);
    }
}

class Parent {
    void show() {
        System.out.println("Parent show");
    }
}

class Child extends Parent {
    // This is method overriding
    void show() {
        System.out.println("Child show");
    }
}

public class OverloadOverride {
    public static void main(String[] args) {
        Test t = new Test();
        t.display(10);
        t.display("Hello");
        
        Child c = new Child();
        c.show();
    }
}
