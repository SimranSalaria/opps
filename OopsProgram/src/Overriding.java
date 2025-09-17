class Student {
    String name;

    public void write() {
        System.out.println("i can write neatly");
    }
}

    class Weak extends Student {
        @Override //write here just to tell compiler we are using overriding 
        public void write() {
            System.out.println("my writing is the cursive");
        }
    }

public class Overriding {
    public static void main(String[] args) {
        Weak t1 = new Weak();
        t1.name = "simi";
        System.out.println(t1.name);
        t1.write();
    }
}

