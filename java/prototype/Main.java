public class Main {

    public static void main(String[] args) {

        PrototypeRegistry registry = new PrototypeRegistry();

        // Register prototypes (one time)
        registry.register("resume", new Resume());
        registry.register("invoice", new Invoice());

        // Clone instead of new
        Document doc1 = (Document) registry.get("resume");
        doc1.setTitle("Kriti Resume");
        doc1.show();

        Document doc2 = (Document) registry.get("invoice");
        doc2.setTitle("January Invoice");
        doc2.show();

        // Another resume (fresh clone)
        Document doc3 = (Document) registry.get("resume");
        doc3.show();
    }
}
