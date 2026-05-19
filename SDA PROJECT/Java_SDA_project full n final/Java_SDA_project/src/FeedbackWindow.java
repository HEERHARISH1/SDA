import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FeedbackWindow {

    @SuppressWarnings("unchecked")
    public static void display(Stage primaryStage) {
        Stage window = new Stage();
        window.setTitle("Feedback");

        // Create root layout
        AnchorPane root = new AnchorPane();
        root.setPrefSize(800, 600);

        // Apply background using UIHelper
        UIHelper.setBackground(root, "file:src/bg.jpg");

        // Title Label
        Label titleLabel = UIHelper.createStyledLabel("Feedback");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");
        titleLabel.setLayoutX(320);
        titleLabel.setLayoutY(20);

        // TableView for Feedback
        TableView<Feedback> table = new TableView<>();
        table.setLayoutX(50);
        table.setLayoutY(80);
        table.setPrefWidth(700);
        table.setPrefHeight(400);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Feedback, Integer> productIdColumn = new TableColumn<>("Product ID");
        productIdColumn.setCellValueFactory(cellData -> cellData.getValue().productIdProperty().asObject());
        productIdColumn.setPrefWidth(150);

        TableColumn<Feedback, Integer> ratingColumn = new TableColumn<>("Rating");
        ratingColumn.setCellValueFactory(cellData -> cellData.getValue().ratingProperty().asObject());
        ratingColumn.setPrefWidth(100);

        TableColumn<Feedback, String> commentColumn = new TableColumn<>("Comment");
        commentColumn.setCellValueFactory(cellData -> cellData.getValue().commentProperty());
        commentColumn.setPrefWidth(450);

        table.getColumns().addAll(productIdColumn, ratingColumn, commentColumn);

        // Populate table with feedback data
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT f.product_id, f.rating, f.comment " +
                         "FROM Feedback f " ;
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                table.getItems().add(new Feedback(
                        rs.getInt("product_id"),
                        rs.getInt("rating"),
                        rs.getString("comment")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Back Button
         Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            new UserModePage().start(primaryStage); // Navigate back to user mode
            window.close();
        });

        // Add all components to root layout
        root.getChildren().addAll(titleLabel, table, backButton);

        // Create and set the scene
        Scene scene = new Scene(root);
        window.setScene(scene);
        window.show();
    }
}
