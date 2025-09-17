package oopsBasic;

public class constructor {
    private int rollNo;
     private String name;
    int fee;
    constructor(){//constructor chaining
        this(23,"simi",2900);
        System.out.println("Constructor without parameter");
    }
    constructor(int rollNo,String name,int fee){
        this.rollNo=rollNo;
        this.name=name;
        this.fee=fee;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void displayDetails(){
        System.out.println("RollNO :"+rollNo);
        System.out.println("Name :"+name);
        System.out.println("Fee :"+fee);
    }
}
