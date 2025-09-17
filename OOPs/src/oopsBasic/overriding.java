package oopsBasic;
class Plane {
    public void takeOff() {
        System.out.println("plane is take off");
    }

    public void flying() {
        System.out.println("plane is flying");
    }

    public void landing() {
        System.out.println("Plane is landing");
    }
}
    class CargoPlane extends Plane{
        public void takeOff() {
            System.out.println("CargoPlane is take off");
        }

        public void flying() {
            System.out.println("CargoPlane is flying");
        }

        public void landing() {
            System.out.println("CargoPlane is landing");
        }
    }
    class PassengerPlane extends Plane{
        public void takeOff() {
            System.out.println("PassengerPlane is take off");
        }

        public void flying() {
            System.out.println("PassengerPlane is flying");
        }

        public void landing() {
            System.out.println("PassengerPlane is landing");
        }
    }
    class FighterPlane extends Plane{
        public void takeOff() {
            System.out.println("FighterPlane is take off");
        }

        public void flying() {
            System.out.println("FighterPlane is flying");
        }

        public void landing() {
            System.out.println("FighterPlane is landing");
        }
    }
    //true polymorphism
//same method working for all
    class Airport{
    public void allowPlane(Plane p){
        p.takeOff();
        p.flying();
        p.landing();
        System.out.println();
        }
    }

public class overriding {
    public static void main(String[] args) {
    PassengerPlane p=new PassengerPlane();
    CargoPlane c=new CargoPlane();
    FighterPlane f=new FighterPlane();

    Airport a=new Airport();
    a.allowPlane(p);
    a.allowPlane(c);
    a.allowPlane(f);

    }
}
