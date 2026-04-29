package org.example.zamovlennia;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class MainController {

    private GenericDao<Customer> customerDao = new GenericDao<>(Customer.class);
    private GenericDao<Product> productDao = new GenericDao<>(Product.class);
    private GenericDao<CustomerOrder> orderDao = new GenericDao<>(CustomerOrder.class);

    @FXML private TextField customerNameField;
    @FXML private TextField customerAddressField;
    @FXML private TextField customerPhoneField;
    @FXML private TextField customerContactField;
    @FXML private TableView<Customer> customerTable;

    @FXML private TextField productDescField;
    @FXML private TextField productPriceField;
    @FXML private CheckBox productDeliveryCheck;
    @FXML private TableView<Product> productTable;

    @FXML private ComboBox<Customer> orderCustomerBox;
    @FXML private ComboBox<Product> orderProductBox;
    @FXML private TextField orderQuantityField;
    @FXML private DatePicker orderDatePicker;
    @FXML private TableView<CustomerOrder> orderTable;

    @FXML
    public void initialize() {
        updateCustomerTable();
        updateProductTable();
        updateOrderTable();
        refreshComboBoxes();
    }

    @FXML
    public void addCustomer(ActionEvent event) {
        Customer customer = new Customer();
        customer.setName(customerNameField.getText());
        customer.setAddress(customerAddressField.getText());
        customer.setPhone(customerPhoneField.getText());
        customer.setContactPerson(customerContactField.getText());

        customerDao.save(customer);
        updateCustomerTable();
        refreshComboBoxes();

        customerNameField.clear();
        customerAddressField.clear();
        customerPhoneField.clear();
        customerContactField.clear();
    }

    @FXML
    public void addProduct(ActionEvent event) {
        Product product = new Product();
        product.setDescription(productDescField.getText());

        double price = 0.0;
        try {
            price = Double.parseDouble(productPriceField.getText());
        } catch (Exception e) {
            price = 0.0;
        }
        product.setPrice(price);

        if (productDeliveryCheck.isSelected()) {
            product.setDeliveryAvailable(true);
        } else {
            product.setDeliveryAvailable(false);
        }

        productDao.save(product);
        updateProductTable();
        refreshComboBoxes();

        productDescField.clear();
        productPriceField.clear();
        productDeliveryCheck.setSelected(false);
    }

    @FXML
    public void addOrder(ActionEvent event) {
        CustomerOrder order = new CustomerOrder();
        order.setCustomer(orderCustomerBox.getValue());
        order.setProduct(orderProductBox.getValue());

        int qty = 0;
        try {
            qty = Integer.parseInt(orderQuantityField.getText());
        } catch (Exception e) {
            qty = 0;
        }
        order.setQuantity(qty);
        order.setOrderDate(orderDatePicker.getValue());

        orderDao.save(order);
        updateOrderTable();

        orderQuantityField.clear();
        orderDatePicker.setValue(null);
        orderCustomerBox.setValue(null);
        orderProductBox.setValue(null);
    }

    @FXML
    public void refreshComboBoxes() {
        List<Customer> cList = customerDao.findAll();
        ObservableList<Customer> cObs = FXCollections.observableArrayList();
        for (Customer c : cList) {
            cObs.add(c);
        }
        orderCustomerBox.setItems(cObs);

        List<Product> pList = productDao.findAll();
        ObservableList<Product> pObs = FXCollections.observableArrayList();
        for (Product p : pList) {
            pObs.add(p);
        }
        orderProductBox.setItems(pObs);
    }

    private void updateCustomerTable() {
        List<Customer> list = customerDao.findAll();
        ObservableList<Customer> observableList = FXCollections.observableArrayList();
        for (Customer c : list) {
            observableList.add(c);
        }
        customerTable.setItems(observableList);
    }

    private void updateProductTable() {
        List<Product> list = productDao.findAll();
        ObservableList<Product> observableList = FXCollections.observableArrayList();
        for (Product p : list) {
            observableList.add(p);
        }
        productTable.setItems(observableList);
    }

    private void updateOrderTable() {
        List<CustomerOrder> list = orderDao.findAll();
        ObservableList<CustomerOrder> observableList = FXCollections.observableArrayList();
        for (CustomerOrder o : list) {
            observableList.add(o);
        }
        orderTable.setItems(observableList);
    }
}
