package work.test;

public class Bain {
    static String main = "ONE";
    
    public Bain() {
        System.out.println("TWO");
    }
    
    public static void main(String [] args) {
        main();
    }
    
    public static void main() {
        System.out.println(main);
    }
}
