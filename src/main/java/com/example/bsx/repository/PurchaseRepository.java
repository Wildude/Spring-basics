package com.example.bsx.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.example.bsx.model.Purchase;

@Repository
public class PurchaseRepository {
    // auto-wire
    private JdbcTemplate jdbc;
    public PurchaseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
    // add a record
    public void storePurchase(Purchase purchase) {
        // "INSERT INTO purchase (product, price) VALUES (?, ?)";
        String sql = 
        "INSERT INTO purchase VALUES (DEFAULT, ?, ?)";

        jdbc.update( sql, 
            purchase.getProduct(),
            purchase.getPrice()
        );
    }
    // retrieves all records
    // uses a Rowmapper object
    public List<Purchase> findAllPurchases() {
        String sql = "SELECT * FROM purchase";
        RowMapper<Purchase> purchaseRowMapper = (r, i) -> {
            Purchase rowObject = new Purchase();
            rowObject.setId(r.getInt("id"));
            rowObject.setProduct(r.getString("product"));
            rowObject.setPrice(r.getBigDecimal("price"));
            return rowObject;
        };
        return jdbc.query(sql, purchaseRowMapper);
    }
}
