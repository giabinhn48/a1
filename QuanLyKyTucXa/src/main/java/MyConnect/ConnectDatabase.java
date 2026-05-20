/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MyConnect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author leman
 */
public class ConnectDatabase {
    private String user = "root";
    private String password = "";
    private String host = "localhost";
    private String port="3306";
    private String dbName = "quanlykytucxa";
    private String url = ("jdbc:mysql://"+host+":"+port+"/"+dbName);   
    Connection conn = null;
    
    public Connection openConnection ()
    {
        try {
            conn = DriverManager.getConnection(url,user,password);
        } catch (SQLException ex) {
            Logger.getLogger(ConnectDatabase.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn ;
    }
    
    public void closeConnection ()
    {
        if(conn!=null)
        {
            try {
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConnectDatabase.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
