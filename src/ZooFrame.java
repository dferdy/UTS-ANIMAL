import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ZooFrame extends JFrame {

    // Penyimpanan data menggunakan ArrayList [cite: 44]
    private ArrayList<Animal> zoo = new ArrayList<>();

    // Komponen GUI [cite: 33]
    private JTextField nameField;
    private JTextField ageField;
    private JComboBox<String> typeComboBox;
    private JTextField attributeField; // Untuk Fur Color
    private JCheckBox canFlyCheckBox;   // Untuk Can Fly
    private JButton addButton;
    private JTextArea displayArea;
    private JLabel attributeLabel;
    private JPanel attributePanel; // Panel untuk menampung input atribut

    public ZooFrame() {
        // Pengaturan Frame Utama [cite: 31]
        setTitle("Digital Zoo Manager");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel Input
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Inisialisasi komponen form [cite: 34]
        nameField = new JTextField(); // [cite: 35]
        ageField = new JTextField(); // [cite: 35]
        typeComboBox = new JComboBox<>(new String[]{"Generic Mammal", "Generic Bird"}); // [cite: 36]
        attributeField = new JTextField(); // [cite: 37]
        canFlyCheckBox = new JCheckBox("Can Fly?"); // [cite: 37]

        // Label untuk atribut yang dinamis
        attributeLabel = new JLabel("Fur Color:");

        // Panel untuk atribut agar bisa diganti-ganti
        attributePanel = new JPanel(new CardLayout());
        attributePanel.add(attributeField, "Mammal");
        attributePanel.add(canFlyCheckBox, "Bird");

        // Menambahkan komponen ke panel input
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("Animal Type:"));
        inputPanel.add(typeComboBox);
        inputPanel.add(attributeLabel);
        inputPanel.add(attributePanel);

        // Tombol Add Animal [cite: 39]
        addButton = new JButton("Add Animal");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(addButton);
        inputPanel.add(new JLabel()); // Placeholder
        inputPanel.add(buttonPanel);

        // Display Area (Log) [cite: 41]
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Zoo Log"));

        // Menambahkan panel ke frame utama [cite: 32]
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- LOGIKA APLIKASI ---

        // Mengubah input atribut berdasarkan pilihan JComboBox
        typeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedType = (String) typeComboBox.getSelectedItem();
                CardLayout cl = (CardLayout) (attributePanel.getLayout());
                if ("Generic Mammal".equals(selectedType)) {
                    attributeLabel.setText("Fur Color:");
                    cl.show(attributePanel, "Mammal");
                } else {
                    attributeLabel.setText("Flight Capability:");
                    cl.show(attributePanel, "Bird");
                }
            }
        });
        // Set default view
        attributeLabel.setText("Fur Color:");
        ((CardLayout)attributePanel.getLayout()).show(attributePanel, "Mammal");

        // Aksi ketika tombol "Add Animal" diklik [cite: 48]
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // 1. Membaca input dari semua field [cite: 49]
                    String name = nameField.getText();
                    int age = Integer.parseInt(ageField.getText());
                    String selectedType = (String) typeComboBox.getSelectedItem();

                    Animal newAnimal = null;

                    // 2. Membuat objek yang benar berdasarkan tipe [cite: 50]
                    if ("Generic Mammal".equals(selectedType)) {
                        String furColor = attributeField.getText();
                        newAnimal = new Mammal(name, age, furColor);
                    } else if ("Generic Bird".equals(selectedType)) {
                        boolean canFly = canFlyCheckBox.isSelected();
                        newAnimal = new Bird(name, age, canFly);
                    }

                    if (newAnimal != null) {
                        // 3. Menambahkan objek ke ArrayList [cite: 51]
                        zoo.add(newAnimal);

                        // 4. Memperbarui JTextArea [cite: 52]
                        String logEntry = String.format(
                                "Added a new %s! Info: %s.\nSound: %s\n\n",
                                selectedType.split(" ")[1], // Mengambil "Mammal" atau "Bird"
                                newAnimal.getInfo(),
                                newAnimal.makeSound()
                        );
                        displayArea.append(logEntry); // [cite: 41, 53, 54]

                        // Mengosongkan field setelah ditambah
                        nameField.setText("");
                        ageField.setText("");
                        attributeField.setText("");
                        canFlyCheckBox.setSelected(false);
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ZooFrame.this,
                            "Please enter a valid number for age.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // Main method untuk menjalankan aplikasi
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ZooFrame().setVisible(true);
            }
        });
    }
}