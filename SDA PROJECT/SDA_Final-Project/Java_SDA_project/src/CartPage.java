import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.util.List;

public class CartPage extends Application {

    private ObservableList<Product> cart;
 public CartPage(List<Product> cart) {
        this.cart = FXCollections.observableArrayList(cart);
    }
    @Override
    public void start(Stage primaryStage) {
        // Create root layout
        AnchorPane root = new AnchorPane();
        root.setPrefSize(800, 600);

        // Set background using UIHelper
        UIHelper.setBackground(root, "file:src/bg.jpg");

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

        // Checkout Button
        Button checkoutButton = UIHelper.createStyledButton("Proceed to Checkout");
        checkoutButton.setLayoutX(400);
        checkoutButton.setLayoutY(520);
        checkoutButton.setOnAction(e -> {
            CheckOutPage checkoutPage = new CheckOutPage(cart);
            checkoutPage.start(primaryStage);
        });

        // Back Button
        Button backButton = UIHelper.createBackButton(primaryStage, new ViewProductsPage(cart));
        backButton.setLayoutX(250);
        backButton.setLayoutY(520);

        // Add elements to root
        root.getChildren().addAll(titleLabel, cartTable, checkoutButton, backButton);

        // Set up the scene
        Scene scene = new Scene(root);
        primaryStage.setTitle("Cart");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
