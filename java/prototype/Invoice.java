public class Invoice extends Document {

    public Invoice() {
        this.title = "Invoice Template";
        this.content = "Items, Price, Total";
    }

    private Invoice(Invoice source) {
        this.title = source.title;
        this.content = source.content;
    }

    @Override
    public Prototype clone() {
        return new Invoice(this);
    }

    @Override
    public void show() {
        System.out.println(title + " | " + content);
    }
}
