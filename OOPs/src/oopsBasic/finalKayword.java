package oopsBasic;
//method with final cannot be over ride in child class
class Parent{
    public final void duty(){
        System.out.println("I am parent class");
    }
}
class Child extends Parent{
//    public void duty(){
//        System.out.println("I am child class");
//    }
}
public class finalKayword {
    public static void main(String[] args) {
        Parent p=new Child();
    }
}
