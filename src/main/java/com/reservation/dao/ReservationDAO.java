package com.reservation.dao;
import com.reservation.model.Reservation;
import java.sql.ResultSet;
import com.reservation.database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;

public class ReservationDAO {
    public Reservation getReservationByPNR(String pnr) {

        String query = "SELECT * FROM reservations WHERE pnr = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (con == null) {
                return null;
            }

            ps.setString(1, pnr);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Reservation(
                        rs.getString("pnr"),
                        rs.getString("passenger_name"),
                        rs.getInt("train_number"),
                        rs.getString("train_name"),
                        rs.getString("class_type"),
                        rs.getString("journey_date"),
                        rs.getString("source"),
                        rs.getString("destination")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public boolean cancelReservation(String pnr) {

        String query = "DELETE FROM reservations WHERE pnr = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (con == null) {
                return false;
            }

            ps.setString(1, pnr);

            int result = ps.executeUpdate();

            return result > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public String bookTicket(String passengerName, int trainNumber,
                             String trainName, String classType,
                             String journeyDate, String source,
                             String destination) {

        String pnr = "PNR" + UUID.randomUUID()
                .toString().substring(0, 8).toUpperCase();

        String query = "INSERT INTO reservations " +
                "(pnr, passenger_name, train_number, train_name, " +
                "class_type, journey_date, source, destination) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (con == null) {
                return null;
            }

            ps.setString(1, pnr);
            ps.setString(2, passengerName);
            ps.setInt(3, trainNumber);
            ps.setString(4, trainName);
            ps.setString(5, classType);
            ps.setDate(6, java.sql.Date.valueOf(journeyDate));
            ps.setString(7, source);
            ps.setString(8, destination);

            int result = ps.executeUpdate();

            if (result > 0) {
                return pnr;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}