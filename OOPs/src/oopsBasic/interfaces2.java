package oopsBasic;
//interfaces cannot have constructor,no static code block
interface IDemo{
    int x=10;//public static final
}
public class interfaces2 implements IDemo {
    public static void main(String[] args) {
        int x=100;//local variable
        System.out.println(x);//local variable gets more priority
        System.out.println(IDemo.x);
        //also call it with class name
        System.out.println(interfaces2.x);
    }
    //we can also a write a interface without variable and methods
    //so it is called marker interface
}
