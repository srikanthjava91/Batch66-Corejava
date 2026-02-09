package com.innerclasses;


//Normal Inner classes.
public class TestOuter {
    private String msg = "Hello from Outer";

    class Inner {
        void showMessage() {
            System.out.println(msg);  // Accessing private member of outer class
        }
    }

    public static void main(String[] args) {
    	TestOuter outer = new TestOuter();
    	TestOuter.Inner inner = outer.new Inner();  // Need outer object to create inner
        inner.showMessage();
    }
}
