class Pen{
    String color;
    String type;//ballpoint or gel
    int age;
    int yearOfBirth;
    public void write() {
        System.out.println("pen writes smoothly");
    }
    public void printColor(){
        System.out.println(this.color);
        }
        public void tellInfo(){
        System.out.println(this.age);
        System.out.println(this.yearOfBirth);
        }

}
public class Class {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.color = "blue";
        p1.type = "gel";
        p1.printColor();
        System.out.println(p1.type);
        Pen p2 = new Pen();
        p2.color = "brown";
        p2.printColor();
        Pen p3 = new Pen();
        p3.age=20;
        p2.age=34;
        p2.yearOfBirth=1978;
        p2.tellInfo();

    }
}
