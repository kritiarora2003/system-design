package java.singleton;
public class Main {

    public static void main(String[] args) {
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();

        if (obj1 == obj2) {
            System.out.println("✅ Both references point to the same instance.");
        } else {
            System.out.println("❌ Different instances exist.");
        }
    }
}
