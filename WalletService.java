package com.tops.wallet;
import java.sql.*;
public class WalletService {
    public void sendMoney(int senderId,int receiverId,double amount) throws Exception{
        Connection con=DBConnection.getConnection();
        con.setAutoCommit(false);
        try{
            // debit-credit logic here
            con.commit();
        }catch(Exception e){
            con.rollback();
            throw e;
        }
    }
}
