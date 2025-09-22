public class Bird extends Animal { //
    private boolean canFly;

    // Constructor yang memanggil constructor parent
    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
    }

    // Getter dan Setter untuk canFly
    public boolean canFly() {
        return canFly;
    }

    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }

    // Override method makeSound
    @Override
    public String makeSound() {
        return "The bird chirps.";
    }

    // Override method getInfo untuk menyertakan kemampuan terbang
    @Override
    public String getInfo() {
        return super.getInfo() + ", Can Fly: " + canFly;
    }
}