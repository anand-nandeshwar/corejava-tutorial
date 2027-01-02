package oops.inheritance;

/**
 * If you extend more than one parent class compiler will prompt the error because of multiple oops.inheritance not supported
 * e.g., class InheritanceSubclass extends ParentClass1, ParentClass2
 */
public class InheritanceSubclass extends ParentClass1 implements IParent1{


    public void show1() {
        System.out.println("Subclass show method..");
    }


    static void add(int a, int b) {
        System.out.println("Subclass add method called. Result:"+(a+b));
    }

    public void mul(int a, int b) {
        System.out.println("Subclass mul method called. Result:"+(a*b));
    }

    public static void main(String[] args) {
        ParentClass1 obj = new ParentClass1();
        obj.show();
        obj.mul(10, 20);
    }
}
