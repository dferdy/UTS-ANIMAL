public class Bird extends Animal { //
    private boolean canFly; // [cite: 23]

    // Constructor yang memanggil constructor parent [cite: 24]
    public Bird(String name, int age, boolean canFly) {
        super(name, age); // [cite: 24]
        this.canFly = canFly;
    }

    // Getter dan Setter untuk canFly [cite: 25]
    public boolean canFly() {
        return canFly;
    }

    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }

    // Override method makeSound [cite: 27]
    @Override
    public String makeSound() {
        return "The bird chirps.";
    }

    // Override method getInfo untuk menyertakan kemampuan terbang [cite: 28]
    @Override
    public String getInfo() {
        return super.getInfo() + ", Can Fly: " + canFly;
    }
}