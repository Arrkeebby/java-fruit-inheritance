public class Apple extends Fruit {
    private String variety;
    private boolean isRipe;

    public Apple(String name, String variety, boolean isRipe) {
        super(name);
        this.variety = variety;
        this.isRipe = isRipe;
    }

    @Override
    public void describe() {
        System.out.println(name + " (" + variety + ", ripe: " + isRipe + ")");
    }
}