import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FeedbackWindow {

    private int userId; // ID of t
        public FeedbackWindow() {
            // Initialize FeedbackWindow
        }
    
        
        
    public FeedbackWindow(int userId) {
        this.userId = userId; // Pass the logged-in user ID to filter their rentals
    }

    public void display(Stage primaryStage) {
        Stage window = new Stage();
        window.setTitle("Provide Feedback");

        // Create root layout
        VBox root = new VBox(10);
        root.setPrefSize(600, 400);
        root.setPadding(new javafx.geometry.Insets(10));
        root.setAlignment(javafx.geometry.Pos.CENTER);

        // Title Label
        Label titleLabel = new Label("Provide Feedback for Your Rentals");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Dropdown to select rented products
        ComboBox<String> rentalDropdown = new ComboBox<>();
        rentalDropdown.setPromptText("Select a product to provide feedback");

        // Load rented products into the dropdown
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT r.product_id, p.name " +
                         "FROM Rentals r " +
                         "JOIN Products p ON r.product_id = p.product_id " +
                         "WHERE r.renter_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId); // Filter by the logged-in user ID
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rentalDropdown.getItems().add(rs.getInt("product_id") + " - " + rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Rating Slider
        Label ratingLabel = new Label("Rating (1-5):");
        Slider ratingSlider = new Slider(1, 5, 3);
        ratingSlider.setShowTickMarks(true);
        ratingSlider.setShowTickLabels(true);
        ratingSlider.setMajorTickUnit(1);
        ratingSlider.setSnapToTicks(true);

        // Comment TextArea
        Label commentLabel = new Label("Comment:");
        TextArea commentArea = new TextArea();
        commentArea.setPromptText("Write your feedback here...");

        // Submit Button
        Button submitButton = new Button("Submit Feedback");
        submitButton.setOnAction(e -> {
            String selectedRental = rentalDropdown.getValue();
            if (selectedRental == null || commentArea.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a product and enter a comment.", ButtonType.OK);
                alert.show();
                return;
            }

            int productId = Integer.parseInt(selectedRental.split(" - ")[0]);
            int rating = (int) ratingSlider.getValue();
            String comment = commentArea.getText();

            // Save feedback to the database
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO Feedback (product_id, rating, comment) VALUES (?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, productId);
                stmt.setInt(2, rating);
                stmt.setString(3, comment);
                stmt.executeUpdate();

                Alert successAlert = new Alert(Alert.AlertType.INFORMATION, "Feedback submitted successfully!", ButtonType.OK);
                successAlert.show();

                // Clear inputs
                rentalDropdown.getSelectionModel().clearSelection();
                commentArea.clear();
                ratingSlider.setValue(3);
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Error submitting feedback. Try again.", ButtonType.OK);
                errorAlert.show();
            }
        });

        // Back Button
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            new UserModePage().start(primaryStage); // Navigate back to user mode
            window.close();
        });

        // Add components to layout
        root.getChildren().addAll(titleLabel, rentalDropdown, ratingLabel, ratingSlider, commentLabel, commentArea, submitButton, backButton);

        // Create and set the scene
        Scene scene = new Scene(root);
        window.setScene(scene);
        window.show();
    }
}
