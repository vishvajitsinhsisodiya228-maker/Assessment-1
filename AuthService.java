package com.tops.wallet;
import java.sql.*;
public class AuthService {
    public boolean login(String username,String password) throws Exception{
        Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(
        "select * from users where username=? and password=?");
        ps.setString(1,username);
        ps.setString(2,password);
        ResultSet rs=ps.executeQuery();
        return rs.next();
    }
}
