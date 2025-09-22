public class Mammal extends Animal { //
    private String furColor;

    // Constructor yang memanggil constructor parent
    public Mammal(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }

    // Getter dan Setter untuk furColor
    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    // Override method makeSound
    @Override
    public String makeSound() {
        return "The mammal makes a sound.";
    }

    // Override method getInfo untuk menyertakan warna bulu
    @Override
    public String getInfo() {
        return super.getInfo() + ", Fur Color: " + furColor;
    }
}