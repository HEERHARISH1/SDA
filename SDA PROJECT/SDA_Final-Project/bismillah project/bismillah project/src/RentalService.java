import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RentalService {

    public List<Rental> getRentalsByUserEmail(String email) {
        List<Rental> rentals = new ArrayList<>();
        String query = "SELECT r.rental_id, r.product_id, r.start_date, r.end_date, r.status " +
                       "FROM Rentals r " +
                       "JOIN Users u ON r.renter_id = u.id " +
                       "WHERE u.email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Rental rental = new Rental(
                        rs.getInt("rental_id"),
                        rs.getInt("product_id"),
                        rs.getString("start_date"),
                        rs.getString("end_date"),
                        rs.getString("status")
                );

               // System.out.println(rental);
                System.out.println("\n");
                rentals.add(rental);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rentals;
    }
}