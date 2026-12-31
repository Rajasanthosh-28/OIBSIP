package com.reservation;

import com.reservation.database.DBConnection;
import com.reservation.database.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateAdminPassword {

    public static void main(String[] args) {

        String password = "admin123";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        String query =
                "UPDATE users SET password = ? WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            ps.setString(1, hashedPassword);
            ps.setString(2, "admin");

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Admin password secured successfully!");
            } else {
                System.out.println("Admin account not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}