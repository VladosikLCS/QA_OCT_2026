package org.prog.session13;

import org.testng.annotations.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class SQLUpdateDemo {

    @Test
    public void updatePrice() throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db",
                "root",
                "password"
        );

        String sql = "UPDATE phones SET price = ? WHERE goods_id = ?";

        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setBigDecimal(1, new java.math.BigDecimal("74999"));
        stmt.setString(2, "1219181");

        int rows = stmt.executeUpdate();

        System.out.println("Изменено записей: " + rows);

        stmt.close();
        conn.close();
    }
}
