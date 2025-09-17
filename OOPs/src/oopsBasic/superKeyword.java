package oopsBasic;
 abstract class Person{
    String name;
    int age;
    int height;
    //we create here constructor to get properties from parent class to child class
    Person(String name,int age,int height){
        this.name=name;
        this.age=age;
        this.height=height;
    }
}
class Student extends Person{
    int marks;
    float avg;
   Student(String name,int age,int height,int marks,float avg){
       super(name,age,height);
       this.marks=marks;
       this.avg=avg;
   }
   public void display(){
       System.out.println("Name   is ::"+name);
       System.out.println("age    is ::"+age);
       System.out.println("height is ::"+height);
       System.out.println("marks  is ::"+marks);
       System.out.println("avg    is ::"+avg);
   }
}
public class superKeyword {
    public static void main(String[] args) {
    Student ss=new Student("Simran",20,5,100,50.5f);
    ss.display();
    }
}
