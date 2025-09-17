package oopsBasic;

public class classUsage {
    private String make;
    private String name="x";
    private String color="Black";
    private int doors=8;

    public void setMake(String make){
        this.make=make;
    }

    public int getDoors() {
        return doors;
    }

    public boolean isConvertible() {
        return convertible;
    }

    private boolean convertible=true;
    public void describeCar(){
        System.out.println(doors+"-Door "+
                color+" "+
                make+" "+
                (convertible?"Convertible":" "));
    }

}
