public class Animal {
    private String name; // [cite: 7]
    private int age; // [cite: 7]

    // Constructor untuk inisialisasi nama dan umur [cite: 8]
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters dan Setters [cite: 9]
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

    // Method untuk suara [cite: 11]
    public String makeSound() {
        return "The animal makes a sound.";
    }

    // Method untuk informasi [cite: 12]
    public String getInfo() {
        return "Name: " + name + ", Age: " + age;
    }
}