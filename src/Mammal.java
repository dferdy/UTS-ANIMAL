public class Mammal extends Animal { //
    private String furColor; // [cite: 15]

    // Constructor yang memanggil constructor parent [cite: 16]
    public Mammal(String name, int age, String furColor) {
        super(name, age); // [cite: 16]
        this.furColor = furColor;
    }

    // Getter dan Setter untuk furColor [cite: 17]
    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    // Override method makeSound [cite: 19]
    @Override
    public String makeSound() {
        return "The mammal makes a sound.";
    }

    // Override method getInfo untuk menyertakan warna bulu [cite: 20]
    @Override
    public String getInfo() {
        return super.getInfo() + ", Fur Color: " + furColor;
    }
}