public class Fruit {
    protected String name;

    public Fruit(String name) {
        this.name = name;
    }

    public void describe() {
        System.out.println(name + " is a fruit");
    }
}