import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class InvoiceGUI extends JFrame {
    private JTextField nameField, priceField, quantityField;
    private JTextArea outputArea;
    private Invoice invoice;

    public InvoiceGUI() {
        setTitle("Invoice Application");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        invoice = new Invoice();

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Line Item"));

        inputPanel.add(new JLabel("Product Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Unit Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        inputPanel.add(quantityField);

        JButton addButton = new JButton("Add Item");
        JButton showButton = new JButton("Show Invoice");
        inputPanel.add(addButton);
        inputPanel.add(showButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener((ActionEvent e) -> {
            try {
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int qty = Integer.parseInt(quantityField.getText().trim());

                Product p = new Product(name, price);
                LineItem item = new LineItem(p, qty);
                invoice.addItem(item);

                nameField.setText("");
                priceField.setText("");
                quantityField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Try again.");
            }
        });

        showButton.addActionListener(e -> outputArea.setText(invoice.toString()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InvoiceGUI().setVisible(true));
    }
}
