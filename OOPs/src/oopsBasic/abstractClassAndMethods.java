package oopsBasic;
//if make any method abstract also make that class abstract
abstract class Flower{
    public abstract void methodOne();//if a method is abstract than it is define in child class
}
class Rose extends Flower{
    public void methodOne(){
        System.out.println("I am favourite flower of all");
    }
}
public class abstractClassAndMethods {
    public static void main(String[] args) {
        Flower f=new Rose();
        f.methodOne();
    }
}
