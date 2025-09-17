package oopsBasic;
class Addition{
    //can handle many parameters
    public void add(int...args){//make variable arguments but of only int type
       int sum=0;
       for(int ele:args){
           sum+=ele;
       }
        System.out.println(sum);
    }
}

public class variableArguments {
    public static void main(String[] args) {
        Addition ad=new Addition();
        ad.add(2,7);
    }
}
