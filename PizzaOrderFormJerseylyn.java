package com.mycompany.orderingmodulejerseylynquiambao;
import java.awt.*;
import java.awt.event.*;

public class PizzaOrderFormJerseylyn extends Frame {
    Label lblName, lblAddress, lblFlavor, lblPizzaSize, lblPizzaPrice, lblDrinks, lblDrinkSize, lblDrinkPrice, lblItemOrder, lblPrice, lblTotal, lblTotalAmt, lblAmtPay, lblCash, lblChange;
    TextField txtName, txtAddress, txtPizzaPrice, txtDrinkPrice, txtAmt, txtCash, txtChange;
    List listFlavor, listDrinks, listOrder, listPrice;
    Choice cmbPizzaSize, cmbDrinkSize;
    Button btnOrder, btnPay;

    double total = 0;
    
    public PizzaOrderFormJerseylyn() {
        setTitle("Pizza Order Form");
        setSize(700, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        // Label 1
        lblName = new Label("Customer Name");
        lblName.setBounds(30, 50, 100, 20);
        add(lblName);
        // TextField 1
        txtName = new TextField();
        txtName.setBounds(150, 50, 200, 20);
        add(txtName);
        //Label 2
        lblAddress = new Label("Address");
        lblAddress.setBounds(30, 80, 100, 20);
        add(lblAddress);
        //TextField 2
        txtAddress = new TextField();
        txtAddress.setBounds(150, 80, 200, 20);
        add(txtAddress);
        //Label 3
        lblFlavor = new Label("Flavor");
        lblFlavor.setBounds(30, 120, 100, 20);
        add(lblFlavor);
        //List 1
        listFlavor = new List();
        listFlavor.setBounds(30, 140, 120, 80);
        listFlavor.add("Hawaiian");
        listFlavor.add("Ham and Cheese");
        listFlavor.add("Pepperoni");
        listFlavor.add("Overload");
        add(listFlavor);
        //Label 4
        lblPizzaSize = new Label("Pizza Size");
        lblPizzaSize.setBounds(170, 120, 100, 20);
        add(lblPizzaSize);
        //Choice 1
        cmbPizzaSize = new Choice();
        cmbPizzaSize.setBounds(170, 140, 100, 20);
        cmbPizzaSize.add("Small");
        cmbPizzaSize.add("Medium");
        cmbPizzaSize.add("Large");
        cmbPizzaSize.add("Family");
        cmbPizzaSize.addItemListener(e -> {
            switch (cmbPizzaSize.getSelectedItem()) {
                case "Small" -> txtPizzaPrice.setText("300");
                case "Medium" -> txtPizzaPrice.setText("450");
                case "Large" -> txtPizzaPrice.setText("500");
                case "Family" -> txtPizzaPrice.setText("550");
            }
        });
        add(cmbPizzaSize);
        //Label 5
        lblPizzaPrice = new Label("Pizza Price");
        lblPizzaPrice.setBounds(170, 170, 100, 20);
        add(lblPizzaPrice);
        //TextField 3
        txtPizzaPrice = new TextField();
        txtPizzaPrice.setBounds(170, 190, 100, 20);
        txtPizzaPrice.setEditable(false);
        add(txtPizzaPrice);
        //Label 6
        lblDrinks = new Label("Drinks");
        lblDrinks.setBounds(310, 120, 100, 20);
        add(lblDrinks);
        //List 2
        listDrinks = new List();
        listDrinks.setBounds(300, 140, 120, 80);
        listDrinks.add("Water");
        listDrinks.add("Sprite");
        listDrinks.add("Royal");
        listDrinks.add("Iced Tea");
        add(listDrinks);
        //Label 7
        lblDrinkSize = new Label("Drink Size");
        lblDrinkSize.setBounds(440, 120, 100, 20);
        
        add(lblDrinkSize);
        //Choice 2
        cmbDrinkSize = new Choice();
        cmbDrinkSize.setBounds(440, 140, 100, 20);
        cmbDrinkSize.add("Regular");
        cmbDrinkSize.add("Large");
        cmbDrinkSize.addItemListener(e -> {
            switch (cmbDrinkSize.getSelectedItem()) {
                case "Regular" -> txtDrinkPrice.setText("30");
                case "Large" -> txtDrinkPrice.setText("70");
            }
        });
        add(cmbDrinkSize);
        //Label 8
        lblDrinkPrice = new Label("Drink Price");
        lblDrinkPrice.setBounds(440, 170, 100, 20);
        add(lblDrinkPrice);
        //TextField 4
        txtDrinkPrice = new TextField();
        txtDrinkPrice.setBounds(440, 190, 100, 20);
        txtDrinkPrice.setEditable(false);
        add(txtDrinkPrice);
        //Button 1
        btnOrder = new Button("Place your Order");
        btnOrder.setBounds(300, 230, 120, 30);
        btnOrder.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                String pizzaSize = cmbPizzaSize.getSelectedItem();
                String pizzaFlavor = listFlavor.getSelectedItem();
                String pizzaPrice = txtPizzaPrice.getText();

                String drinks =listDrinks.getSelectedItem();
                String drinkSize = cmbDrinkSize.getSelectedItem();
                String drinkPrice = txtDrinkPrice.getText();

                listOrder.add(pizzaFlavor + " " + pizzaSize);
                listPrice.add(pizzaPrice);

                listOrder.add(drinks + " " + drinkSize);
                listPrice.add(drinkPrice);

                int total = 0;
                for (int i = 0; i < listPrice.getItemCount(); i++) {
                    total += Integer.parseInt(listPrice.getItem(i));
                }
                txtAmt.setText(String.valueOf(total));
                lblTotalAmt.setText("₱" + total);
            }
        });
        add(btnOrder);
        //Label 9
        lblItemOrder = new Label("Item Ordered");
        lblItemOrder.setBounds(30, 270, 100, 20);
        add(lblItemOrder);
        //List 3
        listOrder = new List();
        listOrder.setBounds(30, 300, 250, 100);
        add(listOrder);
        //Label 10
        lblPrice = new Label("Price");
        lblPrice.setBounds(290, 270, 100, 20);
        add(lblPrice);
        //List 4
        listPrice = new List();
        listPrice.setBounds(290, 300,100, 100);
        add(listPrice);
        //Label 11
        lblTotal = new Label("Total:");
        lblTotal.setBounds(30, 410, 50, 20);// 400
        add(lblTotal);
        //Label 12
        lblTotalAmt = new Label("0");
        lblTotalAmt.setBounds(80, 410, 100, 20); //400 or 410, 260
        add(lblTotalAmt);
        //Label 13
        lblAmtPay = new Label("Amount to Pay");
        lblAmtPay.setBounds(410, 300, 100, 20);
        add(lblAmtPay);
        //TextField 5
        txtAmt = new TextField("0");
        txtAmt.setBounds(520, 300, 100, 20);
        txtAmt.setEditable(false);
        add(txtAmt);
        //Label 14
        lblCash = new Label("Given Cash");
        lblCash.setBounds(410, 330, 100, 20);
        add(lblCash);
        //TextField 6
        txtCash = new TextField("0");
        txtCash.setBounds(520, 330, 100, 20);
        add(txtCash);
        //Button 2
        btnPay = new Button("Pay Order");
        btnPay.setBounds(520, 400, 100, 30);
        btnPay.addActionListener(e -> {
            try {
                int totalAmount = Integer.parseInt(txtAmt.getText());
                int cashGiven = Integer.parseInt(txtCash.getText());

                if (cashGiven < totalAmount) {
                    txtChange.setText("Insufficient");
                } else {
                    int change = cashGiven - totalAmount;
                    txtChange.setText(String.valueOf(change));
                }
            } catch (NumberFormatException ex) {
                txtChange.setText("Invalid input");
            }
        });
        add(btnPay);
        //Label 15
        lblChange = new Label("Change");
        lblChange.setBounds(410, 360, 100, 20);
        add(lblChange);
        //TextField 7
        txtChange = new TextField("0");
        txtChange.setBounds(520, 360, 100, 20);
        txtChange.setEditable(false);
        add(txtChange);
        
        setVisible(true);
    }
}


