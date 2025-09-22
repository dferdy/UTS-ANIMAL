public class Animal {
    private String name;
    private int age;

    // Constructor untuk inisialisasi nama dan umur
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters dan Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Method untuk suara
    public String makeSound() {
        return "The animal makes a sound.";
    }

    // Method untuk informasi
    public String getInfo() {
        return "Name: " + name + ", Age: " + age;
    }
}