import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

// ================= PRODUCT CLASS =================
class Product {
    int id;
    String name;
    String category;
    double price;

    Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }
}

// ================= MAIN CLASS =================
public class ShoppingApp extends JFrame {

    CardLayout layout = new CardLayout();
    JPanel mainPanel = new JPanel(layout);

    HashMap<String, String> users = new HashMap<>();

    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JComboBox<String> categoryBox;
    private JLabel cartLabel;

    private ArrayList<Product> productList = new ArrayList<>();
    private ArrayList<Product> cart = new ArrayList<>();

    public ShoppingApp() {
        setTitle("Online Shopping Platform");
        setSize(950, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel.add(loginPanel(), "login");
        mainPanel.add(registerPanel(), "register");
        mainPanel.add(shoppingPanel(), "shop");

        add(mainPanel);
        layout.show(mainPanel, "login");

        setVisible(true);
    }

    // ================= LOGIN PANEL =================
    private JPanel loginPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel top = new JPanel(new FlowLayout());
        top.add(new JLabel("LOGIN PAGE"));

        JPanel center = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton regBtn = new JButton("Register");

        center.add(new JLabel("Username"));
        center.add(user);
        center.add(new JLabel("Password"));
        center.add(pass);
        center.add(loginBtn);
        center.add(regBtn);

        panel.add(top, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String u = user.getText().trim();
                    String p = new String(pass.getPassword()).trim();

                    if (u.isEmpty() || p.isEmpty()) throw new Exception();

                    if (users.containsKey(u) && users.get(u).equals(p)) {
                        layout.show(mainPanel, "shop");
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid Login!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Enter valid username/password");
                }
            }
        });

        regBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                layout.show(mainPanel, "register");
            }
        });

        return panel;
    }

    // ================= REGISTER PANEL =================
    private JPanel registerPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel top = new JPanel(new FlowLayout());
        top.add(new JLabel("REGISTER PAGE"));

        JPanel center = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();

        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back");

        center.add(new JLabel("Username"));
        center.add(user);
        center.add(new JLabel("Password"));
        center.add(pass);
        center.add(registerBtn);
        center.add(backBtn);

        panel.add(top, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);

        registerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String u = user.getText().trim();
                    String p = new String(pass.getPassword()).trim();

                    if (u.isEmpty() || p.isEmpty()) throw new Exception();

                    if (users.containsKey(u)) {
                        JOptionPane.showMessageDialog(null, "User exists!");
                        return;
                    }

                    users.put(u, p);
                    JOptionPane.showMessageDialog(null, "Registered!");
                    layout.show(mainPanel, "login");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Enter valid username/password");
                }
            }
        });

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                layout.show(mainPanel, "login");
            }
        });

        return panel;
    }

    // ================= SHOP PANEL =================
    private JPanel shoppingPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // TOP (FlowLayout)
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(15);
        categoryBox = new JComboBox<>(new String[]{"All", "Electronics", "Clothing"});
        JButton searchBtn = new JButton("Search");
        cartLabel = new JLabel("Cart: 0");

        top.add(new JLabel("Search"));
        top.add(searchField);
        top.add(categoryBox);
        top.add(searchBtn);
        top.add(cartLabel);

        // SIDE (GridLayout)
        JPanel side = new JPanel(new GridLayout(3, 1, 10, 10));
        side.setBorder(BorderFactory.createTitledBorder("Menu"));

        JButton homeBtn = new JButton("Home");
        JButton cartBtn = new JButton("Cart");
        JButton logoutBtn = new JButton("Logout");

        side.add(homeBtn);
        side.add(cartBtn);
        side.add(logoutBtn);

        // TABLE
        String[] cols = {"ID", "Name", "Category", "Price"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);

        // BOTTOM
        JPanel bottom = new JPanel();
        JButton addCart = new JButton("Add to Cart");
        JButton viewCart = new JButton("View Cart");

        bottom.add(addCart);
        bottom.add(viewCart);

        panel.add(top, BorderLayout.NORTH);
        panel.add(side, BorderLayout.WEST);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        loadProducts();
        displayProducts(productList);

        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                search();
            }
        });

        // ✅ ONE LAMBDA ONLY
        addCart.addActionListener(e -> addToCart());

        viewCart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showCart();
            }
        });

        logoutBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                layout.show(mainPanel, "login");
            }
        });

        return panel;
    }

    // ================= DATA =================
    private void loadProducts() {
        productList.add(new Product(1, "iPhone", "Electronics", 80000));
        productList.add(new Product(2, "Samsung TV", "Electronics", 50000));
        productList.add(new Product(3, "Shoes", "Clothing", 5000));
        productList.add(new Product(4, "Laptop", "Electronics", 70000));
        productList.add(new Product(5, "T-Shirt", "Clothing", 1000));
    }

    private void displayProducts(ArrayList<Product> list) {
        model.setRowCount(0);
        for (Product p : list) {
            model.addRow(new Object[]{p.id, p.name, p.category, p.price});
        }
    }

    private void search() {
        String key = searchField.getText().toLowerCase();
        String cat = categoryBox.getSelectedItem().toString();

        ArrayList<Product> filtered = new ArrayList<>();

        for (Product p : productList) {
            if ((p.name.toLowerCase().contains(key)) &&
                (cat.equals("All") || p.category.equals(cat))) {
                filtered.add(p);
            }
        }

        displayProducts(filtered);
    }

    private void addToCart() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select product!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        for (Product p : productList) {
            if (p.id == id) {
                cart.add(p);
                cartLabel.setText("Cart: " + cart.size());
                JOptionPane.showMessageDialog(this, "Added: " + p.name);
            }
        }
    }

    private void showCart() {
        StringBuilder sb = new StringBuilder();
        double total = 0;

        for (Product p : cart) {
            sb.append(p.name).append(" - Rs ").append(p.price).append("\n");
            total += p.price;
        }

        sb.append("\nTotal: Rs ").append(total);

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        new ShoppingApp();
    }
}