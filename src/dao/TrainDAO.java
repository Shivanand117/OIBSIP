package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Train;
import util.DBConnection;

public class TrainDAO {
    public Train getTrainByNumber(int trainNumber) {
    	String 	 sql="SELECT *  FROM trains WHERE train_number=?";
    	

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, trainNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

            	Train train =
            	        new Train(
            	                rs.getInt("train_number"),
            	                rs.getString("train_name"),
            	                rs.getString("source"),
            	                rs.getString("destination"),
            	                rs.getTime("departure_time").toLocalTime(),
            	                rs.getTime("arrival_time").toLocalTime()
            	        );

                return train;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
        }
    }

