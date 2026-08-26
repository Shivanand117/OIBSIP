package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import model.Reservation;
import util.DBConnection;

public class ReservationDAO {
	public boolean saveReservation(Reservation reservation) {

        String sql = "INSERT INTO reservations "
                   + "(pnr, passenger_name, train_number, train_name, "
                   + "class_type, journey_date, source, destination) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, reservation.getPnr());

            ps.setString(2, reservation.getPassengerName());

            ps.setInt(3, reservation.getTrainNumber());

            ps.setString(4, reservation.getTrainName());

            ps.setString(5, reservation.getClassType());

            ps.setDate(
                6,
                java.sql.Date.valueOf(
                    reservation.getJourneyDate()
                )
            );

            ps.setString(7, reservation.getSource());

            ps.setString(8, reservation.getDestination());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
}
	
	public Reservation getReservationByPNR(long pnr) {

	    String sql = "SELECT * FROM reservations WHERE pnr = ?";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql)
	    ) {

	        ps.setLong(1, pnr);

	        ResultSet rs = ps.executeQuery();
            
	        if (rs.next()) {

	            Reservation reservation = new Reservation();

	            reservation.setPnr(
	                    rs.getLong("pnr"));

	            reservation.setPassengerName(
	                    rs.getString("passenger_name"));

	            reservation.setTrainNumber(
	                    rs.getInt("train_number"));

	            reservation.setTrainName(
	                    rs.getString("train_name"));

	            reservation.setClassType(
	                    rs.getString("class_type"));

	            reservation.setJourneyDate(
	                    rs.getDate("journey_date").toLocalDate());

	            reservation.setSource(
	                    rs.getString("source"));

	            reservation.setDestination(
	                    rs.getString("destination"));

	            return reservation;
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return null;
	}
	
	
	public boolean cancelReservation(long pnr) {

	    String sql =
	            "DELETE FROM reservations WHERE pnr = ?";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql)
	    ) {

	        ps.setLong(1, pnr);

	        int rows = ps.executeUpdate();

	        return rows > 0;

	    } catch (Exception e) {

	        e.printStackTrace();

	        return false;
	    }
	}
	
	
	public boolean pnrExists(long pnr) {

	    String sql =
	            "SELECT pnr FROM reservations WHERE pnr = ?";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(sql)
	    ) {

	        ps.setLong(1, pnr);

	        ResultSet rs = ps.executeQuery();

	        return rs.next();

	    } catch (Exception e) {

	        e.printStackTrace();

	        return false;
	    }
	}
}
