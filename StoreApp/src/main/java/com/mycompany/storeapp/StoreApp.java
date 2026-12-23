package com.mycompany.storeapp;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StoreApp extends JFrame {
    private List<Product> products = new ArrayList<>();
    private DefaultListModel<Product> listModel = new DefaultListModel<>();
    private JList<Product> productList = new JList<>(listModel);
    private JTextField nameField, priceField, qtyField, customerField;

    public StoreApp() {
        setTitle("Система управления складом и продажами - Магазин");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        ImageIcon logoIcon = new ImageIcon("logo.png"); 
        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setBounds(0, 0, 50, 50);
        
        JPanel animationPanel = new JPanel();
        animationPanel.setLayout(null);
        animationPanel.setPreferredSize(new Dimension(700, 60));
        animationPanel.add(logoLabel);
        add(animationPanel, BorderLayout.NORTH);


        Timer timer = new Timer(30, e -> {
            int x = logoLabel.getX();
            if (x < 650) logoLabel.setLocation(x + 2, 10);
            else logoLabel.setLocation(-50, 10);
        });
        timer.start();

        JPanel controlPanel = new JPanel(new GridLayout(5, 2));
        controlPanel.add(new JLabel("Название товара:"));
        nameField = new JTextField();
        controlPanel.add(nameField);

        controlPanel.add(new JLabel("Имя клиента (Продажа):"));
        customerField = new JTextField();
        controlPanel.add(customerField);

        controlPanel.add(new JLabel("Цена:"));
        priceField = new JTextField();
        controlPanel.add(priceField);

        controlPanel.add(new JLabel("Количество:"));
        qtyField = new JTextField();
        controlPanel.add(qtyField);

        JButton addButton = new JButton("Добавить в базу");
        addButton.addActionListener(e -> addProduct());
        controlPanel.add(addButton);

        JButton deleteButton = new JButton("Удалить запись");
        deleteButton.addActionListener(e -> deleteProduct());
        controlPanel.add(deleteButton);

        add(new JScrollPane(productList), BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        products.add(new Product(1, "Ноутбук", 50000, 10, "Иванов И.И."));
        products.add(new Product(2, "Мышь", 1500, 50, "Петров П.П."));
        updateList();
    }

    private void addProduct() {
        try {
            int id = products.size() + 1;
            String name = nameField.getText();
            String customer = customerField.getText();
            double price = Double.parseDouble(priceField.getText());
            int qty = Integer.parseInt(qtyField.getText());
            products.add(new Product(id, name, price, qty, customer));
            updateList();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ошибка ввода данных! Заполните все поля.");
        }
    }

    private void deleteProduct() {
        int index = productList.getSelectedIndex();
        if (index != -1) {
            products.remove(index);
            updateList();
        }
    }

    private void updateList() {
        listModel.clear();
        for (Product p : products) listModel.addElement(p);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StoreApp().setVisible(true));
    }
}
