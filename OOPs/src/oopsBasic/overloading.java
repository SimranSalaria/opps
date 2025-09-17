package oopsBasic;
class Learning{
    public void add(int a){
        System.out.println("int argument");
    }
    public void add(float b){
        System.out.println("float argument");
    }
    public void add(long c){
        System.out.println("long argument");
    }
}
public class overloading {
    public static void main(String[] args) {
        Learning l=new Learning();
        l.add('a');//gets converted to int implicit binding
        l.add(19l);//gets converted to float implicit binding
// if there are methods like
        //add(int,float)
        //and
        //add(float,int)
        //compiler get confused whom to call ambiguous call as it can do binding
        //for both it can convert both so give compile time error
    }
}
