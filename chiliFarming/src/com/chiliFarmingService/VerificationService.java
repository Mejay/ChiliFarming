package com.chiliFarmingService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Random;

import com.chiliFarmingHelperClass.DatabaseConnection;

public class VerificationService {

	public String generateCode() {

	    Random random = new Random();

	    int number = 100000 + random.nextInt(900000);

	    return String.valueOf(number);
	}
	
	public Timestamp getExpirationTime() {

	    return Timestamp.valueOf(
	            LocalDateTime.now().plusMinutes(10)
	    );

	}
	
	public boolean saveVerificationCode(
	        int userId,
	        String code) {

	    String sql =
	        "INSERT INTO verification_codes " +
	        "(user_id, code, expires_at) " +
	        "VALUES (?, ?, ?)";

	    try (
	        Connection conn =
	            DatabaseConnection.getConnection();

	        PreparedStatement pst =
	            conn.prepareStatement(sql)
	    ) {

	        pst.setInt(1, userId);

	        pst.setString(2, code);

	        pst.setTimestamp(3, getExpirationTime());

	        return pst.executeUpdate() > 0;

	    } catch (Exception e) {

	        e.printStackTrace();

	        return false;

	    }

	}
	
	public int getUserIdByUsernameOrEmail(String input) {

	    String sql =
	        "SELECT user_id FROM users WHERE username = ? OR email = ?";

	    try (
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement pst = conn.prepareStatement(sql)
	    ) {

	        pst.setString(1, input);
	        pst.setString(2, input);

	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	            return rs.getInt("user_id");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    // User not found
	    return -1;
	}
	
	public boolean verifyCode(int userId, String code) {

	    String sql =
	        "SELECT * FROM verification_codes " +
	        "WHERE user_id = ? " +
	        "AND code = ? " +
	        "AND used = FALSE " +
	        "AND expires_at > NOW()";

	    try (
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement pst = conn.prepareStatement(sql)
	    ) {

	        pst.setInt(1, userId);
	        pst.setString(2, code);

	        ResultSet rs = pst.executeQuery();

	        boolean valid = rs.next();

	        rs.close();

	        return valid;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public boolean markCodeAsUsed(int userId, String code) {

	    String sql =
	        "UPDATE verification_codes " +
	        "SET used = TRUE " +
	        "WHERE user_id = ? AND code = ?";

	    try (
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement pst = conn.prepareStatement(sql)
	    ) {

	        pst.setInt(1, userId);
	        pst.setString(2, code);

	        return pst.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public void removeExpiredCodes() {

	    String sql =
	        "DELETE FROM verification_codes " +
	        "WHERE expires_at < NOW()";

	    try (
	        Connection conn = DatabaseConnection.getConnection();
	        PreparedStatement pst = conn.prepareStatement(sql)
	    ) {

	        pst.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
