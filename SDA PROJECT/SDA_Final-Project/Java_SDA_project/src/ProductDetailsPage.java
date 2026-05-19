import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class ProductDetailsPage extends Application {

    private Product product;
    private List<Product> cart;
    

    public ProductDetailsPage(Product product, List<Product> cart) {
        this.product = product;
        this.cart = cart;
    }

    @Override
    public void start(Stage primaryStage) {
        // Root Layout
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        // Set background using UIHelper
        UIHelper.setBackground(root, "file:src/bg.jpg");

        // Title
        Label titleLabel = new Label("Product Details");
        titleLabel.setFont(UIHelper.getTitleFont());
        titleLabel.setStyle("-fx-text-fill: #ffffff;"); // White text for visibility

        // Product Image
        ImageView productImage = new ImageView();
        try {
            productImage.setImage(new Image(product.getImageUrl(), 200, 200, false, true));
        } catch (Exception e) {
            productImage.setImage(new Image("file:src/default_image.png", 200, 200, false, true)); // Fallback image
        }

        // Product Details
        Label productName = UIHelper.createStyledLabel("Name: " + product.getName());
        Label productDescription = UIHelper.createStyledLabel("Description: " + product.getDescription());
        Label productPrice = UIHelper.createStyledLabel("Price: $" + product.getPrice());

        // Buttons
        Button addToCartButton = UIHelper.createStyledButton("Add to Cart");
        addToCartButton.setOnAction(e -> {
            if (!cart.contains(product)) { // Avoid duplicate entries
                cart.add(product);
            }
            new ViewProductsPage(cart).start(primaryStage); // Pass updated cart to the products page
        });

        Button backButton = UIHelper.createBackButton(primaryStage, new ViewProductsPage(cart));

        // Layout Details
        root.getChildren().addAll(titleLabel, productImage, productName, productDescription, productPrice, addToCartButton, backButton);

        // Scene Setup
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("Product Details");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
