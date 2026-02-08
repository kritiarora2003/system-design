public class Resume extends Document {

    public Resume() {
        this.title = "Resume Template";
        this.content = "Name, Skills, Experience";
    }

    private Resume(Resume source) {
        this.title = source.title;
        this.content = source.content;
    }

    @Override
    public Prototype clone() {
        return new Resume(this);
    }

    @Override
    public void show() {
        System.out.println(title + " | " + content);
    }
}
