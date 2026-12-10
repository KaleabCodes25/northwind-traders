package com.pluralsight.data;

import com.pluralsight.models.Supplier;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierDao {
    private final DataSource dataSource;


    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Supplier getById(int supplierId) throws SQLException {
        Supplier supplier = null;

        String sql = "SELECT SupplierID, CompanyName,ContactName,Country FROM suppliers WHERE SupplierID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, supplierId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    supplier = new Supplier(result.getInt("SupplierId"), result.getString("CompanyName")
                            , result.getString("ContactName")
                            , result.getString("Country"));
                }

            } catch (SQLException e) {
                System.out.println("Error getting supplier" + e.getMessage());
            }

        }
        return supplier;
    }
}