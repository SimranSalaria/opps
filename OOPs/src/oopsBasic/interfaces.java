package oopsBasic;
// interface1 can use extend to find relationship between other interface
// a interface can use any number of extended interfaces
//interface1 and class use implements
//a class can use any num of implements
//a class can extend a class and use implements to implement a class
//a class can only extend a single class at a time

interface ICalculator{
    //public abstract
    void add(int a,int b);
    void sub(int a,int b);
    void mul(int a,int b);
    void div(int a,int b);
}
class CalculatorImpl implements ICalculator{
    @Override
    public void add(int a, int b) {
        System.out.println("sum =" + (a + b));
    }
    @Override
    public void sub(int a, int b) {
        System.out.println("sub ="+(a-b));
    }
    @Override
    public void mul(int a, int b) {
        System.out.println("multiplication ="+(a*b));
    }
    @Override
    public void div(int a, int b) {
        System.out.println("Division ="+(a/b));
    }
}
public class interfaces {
    public static void main(String[] args) {
  ICalculator cl=new CalculatorImpl();
  cl.add(10,20);
  cl.sub(100,20);
  cl.mul(10,20);
  cl.div(100,4);
    }
}
