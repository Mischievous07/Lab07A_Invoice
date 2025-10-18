import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Lab07A_Invoice {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InvoiceGUI().setVisible(true));
    }
}
// Holden Kravitz (I am putting my name here because idk)
class InvoiceGUI extends JFrame {

    private JTextField customerNameField;
    private JTextField streetField, cityField, stateField, zipField;
    private JTextField productNameField, unitPriceField, quantityField;
    private JTextArea invoiceArea;
    private List<LineItem> lineItems;

    public InvoiceGUI() {
        setTitle("Invoice Entry");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        lineItems = new ArrayList<>();

        // Customer panel
        JPanel customerPanel = new JPanel(new GridLayout(5,2));
        customerPanel.setBorder(BorderFactory.createTitledBorder("Customer Info"));
        customerPanel.add(new JLabel("Name:"));
        customerNameField = new JTextField();
        customerPanel.add(customerNameField);

        customerPanel.add(new JLabel("Street:"));
        streetField = new JTextField();
        customerPanel.add(streetField);

        customerPanel.add(new JLabel("City:"));
        cityField = new JTextField();
        customerPanel.add(cityField);

        customerPanel.add(new JLabel("State:"));
        stateField = new JTextField();
        customerPanel.add(stateField);

        customerPanel.add(new JLabel("Zip:"));
        zipField = new JTextField();
        customerPanel.add(zipField);

        add(customerPanel, BorderLayout.NORTH);

        // Line item panel
        JPanel lineItemPanel = new JPanel(new GridLayout(4,2));
        lineItemPanel.setBorder(BorderFactory.createTitledBorder("Line Item"));
        lineItemPanel.add(new JLabel("Product Name:"));
        productNameField = new JTextField();
        lineItemPanel.add(productNameField);

        lineItemPanel.add(new JLabel("Unit Price:"));
        unitPriceField = new JTextField();
        lineItemPanel.add(unitPriceField);

        lineItemPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        lineItemPanel.add(quantityField);

        JButton addButton = new JButton("Add Line Item");
        lineItemPanel.add(addButton);

        JButton generateButton = new JButton("Generate Invoice");
        lineItemPanel.add(generateButton);

        add(lineItemPanel, BorderLayout.CENTER);

        // Invoice display area
        invoiceArea = new JTextArea();
        invoiceArea.setEditable(false);
        add(new JScrollPane(invoiceArea), BorderLayout.SOUTH);

        addButton.addActionListener(e -> addLineItem());
        generateButton.addActionListener(e -> generateInvoice());
    }

    private void addLineItem() {
        String name = productNameField.getText();
        double price = Double.parseDouble(unitPriceField.getText());
        int quantity = Integer.parseInt(quantityField.getText());

        Product product = new Product(name, price);
        LineItem item = new LineItem(product, quantity);
        lineItems.add(item);

        productNameField.setText("");
        unitPriceField.setText("");
        quantityField.setText("");
    }

    private void generateInvoice() {
        String customerName = customerNameField.getText();
        Address address = new Address(streetField.getText(), cityField.getText(),
                stateField.getText(), zipField.getText());
        Customer customer = new Customer(customerName, address);
        Invoice invoice = new Invoice("Invoice", customer, lineItems);

        invoiceArea.setText(invoice.toString());
    }
}

// Model classes
class Invoice {
    private String title;
    private Customer customer;
    private List<LineItem> lineItems;

    public Invoice(String title, Customer customer, List<LineItem> lineItems) {
        this.title = title;
        this.customer = customer;
        this.lineItems = new ArrayList<>(lineItems);
    }

    public double calculateTotal() {
        return lineItems.stream().mapToDouble(LineItem::calculateTotal).sum();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(title).append("\n");
        sb.append("Customer: ").append(customer.getName()).append("\n");
        sb.append("Address: ").append(customer.getAddress()).append("\n");
        sb.append("Line Items:\n");
        for(LineItem item : lineItems) {
            sb.append(item).append("\n");
        }
        sb.append("Total Amount Due: $").append(calculateTotal());
        return sb.toString();
    }
}

class LineItem {
    private Product product;
    private int quantity;

    public LineItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double calculateTotal() {
        return product.getUnitPrice() * quantity;
    }

    public String toString() {
        return product.getName() + " - $" + product.getUnitPrice() + " x " + quantity + " = $" + calculateTotal();
    }
}

class Product {
    private String name;
    private double unitPrice;
    public Product(String name, double unitPrice) { this.name = name; this.unitPrice = unitPrice; }
    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
}

class Customer {
    private String name;
    private Address address;
    public Customer(String name, Address address) { this.name = name; this.address = address; }
    public String getName() { return name; }
    public Address getAddress() { return address; }
}

class Address {
    private String street, city, state, zip;
    public Address(String street, String city, String state, String zip) {
        this.street = street; this.city = city; this.state = state; this.zip = zip;
    }
    public String toString() {
        return street + ", " + city + ", " + state + " " + zip;
    }
}
