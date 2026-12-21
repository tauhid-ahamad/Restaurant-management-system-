package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.FoodItem;
import service.RestaurantService;

public class RestaurantManagementGUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtId, txtName, txtPrice;
    private JComboBox<String> cmbCategory;
    private JCheckBox chkAvailable;

    private JTable foodTable;
    private DefaultTableModel tableModel;

    private RestaurantService service;

    public RestaurantManagementGUI() {

        service = new RestaurantService();

        setTitle("Restaurant Management System");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "RESTAURANT MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBorder(
                BorderFactory.createTitledBorder("Food Information")
        );

        formPanel.add(new JLabel("Food ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Food Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Price:"));
        txtPrice = new JTextField();
        formPanel.add(txtPrice);

        formPanel.add(new JLabel("Category:"));

        String[] categories = {
                "Fast Food",
                "Drinks",
                "Snacks",
                "Desserts",
                "Other"
        };

        cmbCategory = new JComboBox<String>(categories);
        formPanel.add(cmbCategory);

        formPanel.add(new JLabel("Availability:"));

        chkAvailable = new JCheckBox("Available");
        chkAvailable.setSelected(true);
        formPanel.add(chkAvailable);

        String[] columns = {
                "Food ID",
                "Food Name",
                "Price",
                "Category",
                "Available"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        foodTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(foodTable);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Food Records")
        );

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));

        JButton btnAdd = new JButton("Add Food");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnAdd.addActionListener(e -> addFood());
        btnUpdate.addActionListener(e -> updateFood());
        btnDelete.addActionListener(e -> deleteFood());
        btnSearch.addActionListener(e -> searchFood());
        btnClear.addActionListener(e -> clearFields());

        foodTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedFood();
            }
        });

        setVisible(true);
    }

    private void addFood() {
        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        double price = Double.parseDouble(txtPrice.getText().trim());
        String category = cmbCategory.getSelectedItem().toString();
        boolean available = chkAvailable.isSelected();

        FoodItem food = new FoodItem(
                id, name, price, category, available
        );

        if (service.addFood(food)) {

            refreshTable();

            JOptionPane.showMessageDialog(
                    this, "Food added successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Food ID already exists!"
            );
        }
    }

    private void searchFood() {
        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter Food ID."
            );

            return;
        }

        FoodItem food = service.searchFood(id);

        if (food != null) {

            txtName.setText(food.getName());
            txtPrice.setText(
                    String.valueOf(food.getPrice())
            );
            cmbCategory.setSelectedItem(food.getCategory());
            chkAvailable.setSelected(food.isAvailable());

            JOptionPane.showMessageDialog(
                    this, "Food found successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    this, "Food not found!"
            );
        }
    }

    private void updateFood() {
        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        double price = Double.parseDouble(txtPrice.getText().trim());
        String category = cmbCategory.getSelectedItem().toString();
        boolean available = chkAvailable.isSelected();

        boolean result = service.updateFood(
                id, name, price, category, available
        );

        if (result) {

            refreshTable();

            JOptionPane.showMessageDialog(
                    this, "Food updated successfully!"
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Food not found!"
            );
        }
    }

    private void deleteFood() {
        String id = txtId.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter Food ID."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this food?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            if (service.deleteFood(id)) {

                refreshTable();

                JOptionPane.showMessageDialog(
                        this, "Food deleted successfully!"
                );

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Food not found!"
                );
            }
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtPrice.setText("");

        cmbCategory.setSelectedIndex(0);

        chkAvailable.setSelected(true);

        foodTable.clearSelection();
    }

    private boolean validateFields() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String priceText = txtPrice.getText().trim();

        if (id.isEmpty() || name.isEmpty() || priceText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill in all fields."
            );

            return false;
        }

        try {

            double price = Double.parseDouble(priceText);

            if (price <= 0) {

                JOptionPane.showMessageDialog(
                        this, "Price must be greater than 0."
                );

                return false;
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid price."
            );

            return false;
        }

        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        for (FoodItem food : service.getAllFoods()) {

            Object[] row = {
                    food.getId(),
                    food.getName(),
                    food.getPrice(),
                    food.getCategory(),
                    food.isAvailable() ? "Yes" : "No"
            };

            tableModel.addRow(row);
        }
    }

    private void loadSelectedFood() {
        int row = foodTable.getSelectedRow();

        if (row >= 0) {

            txtId.setText(
                    tableModel.getValueAt(row, 0).toString()
            );

            txtName.setText(
                    tableModel.getValueAt(row, 1).toString()
            );

            txtPrice.setText(
                    tableModel.getValueAt(row, 2).toString()
            );

            cmbCategory.setSelectedItem(
                    tableModel.getValueAt(row, 3).toString()
            );

            chkAvailable.setSelected(
                    tableModel.getValueAt(row, 4).toString().equals("Yes")
            );
        }
    }
}
