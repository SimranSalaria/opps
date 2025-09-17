public class Instance {
    public static void main(String[] args) {
        String name = "hello";
        boolean result1 = name instanceof String;
        System.out.println("name is the instance of the string " + result1);

        Dog d1 = new Dog();
        boolean out = d1 instanceof Dog;
        System.out.println("d1 is the instance of dog " + out);
        boolean out2 = d1 instanceof Animal;
        System.out.println("d1 is the instance of animal " + out2);
    }
}
    //super class
    class Animal{
    }
    //subclass
    class Dog extends Animal{
    }


