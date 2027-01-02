package oops.inheritance;

public class ParentClass1 {

    public void show(){
        System.out.println("Parent class 1 show method called");
    }

    static void add(int a, int b) {
        System.out.println("Parent 1 add method called. Result:"+(a+b));
    }

    protected void mul(int a, int b) {
        System.out.println("Parent 1 mul method called. Result:"+(a*b));
    }

}
