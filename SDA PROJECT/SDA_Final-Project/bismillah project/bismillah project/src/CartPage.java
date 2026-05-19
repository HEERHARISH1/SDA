import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.util.List;

public class CartPage extends Application {

    private Stage primaryStage;
    private List<Product> cart;

    public CartPage(List<Product> cart) {
        this.cart = cart;
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        // Root Layout
        AnchorPane root = new AnchorPane();
        root.setPrefSize(800, 600);

        // Title Label
        Label titleLabel = new Label("Your Cart");
        titleLabel.setFont(UIHelper.getTitleFont());
        titleLabel.setLayoutX(350);
        titleLabel.setLayoutY(20);

        // Cart Table
        TableView<Product> cartTable = new TableView<>();
        cartTable.setItems(FXCollections.observableArrayList(cart));
        cartTable.setLayoutX(50);
        cartTable.setLayoutY(60);
        cartTable.setPrefSize(700, 400);


        

        // Add columns to the cartTable (assuming Product class has appropriate properties)
        TableColumn<Product, String> nameColumn = new TableColumn<>("Product Name");
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        TableColumn<Product, Double> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(cellData -> cellData.getValue().getPriceProperty().asObject());
        
        cartTable.getColumns().addAll(nameColumn, priceColumn);



        // Make product names clickable as hyperlinks
        nameColumn.setCellFactory(col -> {
            TableCell<Product, String> cell = new TableCell<>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        Hyperlink hyperlink = new Hyperlink(item);
                        hyperlink.setOnAction(e -> {
                            Product selectedProduct = getTableView().getItems().get(getIndex());
                            showProductDetails(primaryStage, selectedProduct);  // Navigate to product details page
                        });
                        setGraphic(hyperlink);  // Set the hyperlink in the table cell
                    }
                }
            };
            return cell;
        });

        // Back Button
        Button backButton = new Button("Back");
        backButton.setLayoutX(50);
        backButton.setLayoutY(500);
        backButton.setOnAction(e -> {
            // Navigate back to the previous page
            new UserModePage().start(primaryStage);
        });

           // Checkout Button
           Button checkoutButton = new Button("Checkout");
           checkoutButton.setLayoutX(150);
           checkoutButton.setLayoutY(500);
           checkoutButton.setOnAction(e -> {
               // Navigate to the CheckOutPage
               ObservableList<Product> observableCart = FXCollections.observableArrayList(cart);
               new CheckOutPage(observableCart).start(primaryStage);
           });
   
           // Add elements to root
           root.getChildren().addAll(titleLabel, cartTable, backButton, checkoutButton);
   
        // Set up the scene
        Scene scene = new Scene(root);
        primaryStage.setTitle("Cart");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Show Product Details Page when a product is clicked
    private void showProductDetails(Stage primaryStage, Product product) {
        // Pass product to the ProductDetailsPage and open the new page
        System.out.println("entered successfully");
        ProductDetailsPage detailsPage = new ProductDetailsPage(product,cart);
        detailsPage.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}


/* 

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.util.List;

public class CartPage extends Application {

    protected ObservableList<Product> cart;

    public CartPage(List<Product> cart) {
        this.cart = FXCollections.observableArrayList(cart);
    }

    @Override
    public void start(Stage primaryStage) {
        // Create root layout
        AnchorPane root = new AnchorPane();
        root.setPrefSize(800, 600);

        // Set background using UIHelper
       // UIHelper.setBackground(root, "file:src/bg.jpg");

        // Title Label
        Label titleLabel = UIHelper.createStyledLabel("Cart");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
        titleLabel.setLayoutX(350);
        titleLabel.setLayoutY(20);

        // TableView for Cart
        TableView<Product> cartTable = new TableView<>();
        cartTable.setLayoutX(50);
        cartTable.setLayoutY(80);
        cartTable.setPrefWidth(700);
        cartTable.setPrefHeight(400);

        // Table Columns
        TableColumn<Product, String> nameColumn = new TableColumn<>("Product Name");
        nameColumn.setCellValueFactory(data -> data.getValue().getNameProperty());
        nameColumn.setPrefWidth(350);

        TableColumn<Product, Double> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(data -> data.getValue().getPriceProperty().asObject());
        priceColumn.setPrefWidth(150);

        cartTable.getColumns().addAll(nameColumn, priceColumn);
        cartTable.setItems(cart);
        cartTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        

        // Make product names clickable as hyperlinks
        nameColumn.setCellFactory(col -> {
            TableCell<Product, String> cell = new TableCell<>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        Hyperlink hyperlink = new Hyperlink(item);
                        hyperlink.setOnAction(e -> {
                            Product selectedProduct = getTableView().getItems().get(getIndex());
                            showProductDetails(primaryStage, selectedProduct);  // Navigate to product details page
                        });
                        setGraphic(hyperlink);  // Set the hyperlink in the table cell
                    }
                }
            };
            return cell;
        });

        // Add elements to root
        root.getChildren().addAll(titleLabel, cartTable);

        // Set up the scene
        Scene scene = new Scene(root);
        primaryStage.setTitle("Cart");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Show Product Details Page when a product is clicked
    private void showProductDetails(Stage primaryStage, Product product) {
        // Pass product to the ProductDetailsPage and open the new page
        System.out.println("entered successfully");
        ProductDetailsPage detailsPage = new ProductDetailsPage(product,cart);
        detailsPage.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}


*/