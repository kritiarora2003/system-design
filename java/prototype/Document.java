// Document is a class which has title and content
// It implements Prototype interface
public abstract class Document implements Prototype {

    protected String title;
    protected String content;

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    // 👇 explicitly declare public clone()
    @Override
    public abstract Prototype clone();

    public abstract void show();
}
