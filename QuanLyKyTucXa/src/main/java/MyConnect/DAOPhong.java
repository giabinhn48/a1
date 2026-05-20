/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MyConnect;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author leman
 */
public class DAOPhong {

    public List<ListPhong> getAllPhong() {
        List<ListPhong> listPhong = new ArrayList<>();
        ConnectDatabase connectDatabase = new ConnectDatabase();
        String sql = "select * from phong ";
        Connection conn = connectDatabase.openConnection();
        try {
            if (conn != null) {

                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                while (rs.next()) {
                    listPhong.add(new ListPhong(rs.getString("maPhong"),
                            rs.getInt("sucChua"),
                            rs.getInt("soNguoiHienTai"),
                            rs.getString("tinhTrang"),
                            rs.getString("moTa")));
                }

            } else {
                System.out.println("Kết nối thất bại !!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally{
            try {
                conn.close();
            } catch (Exception ex) {
                 Logger.getLogger(DAOPhong.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return listPhong;
    }
    public static boolean insertPhong (ListPhong phong)
    {
        ConnectDatabase insertP = new ConnectDatabase();
        String sql = "insert into phong values('"
                +phong.getMaPhong()+"',"
                +phong.getSucChua()+","
                +phong.getSoNguoiHienTai()+",'"
                +phong.getTinhTrang()+"','"
                +phong.getMoTa()+"')";
        Connection conn = insertP.openConnection();
        if ( conn != null)
        {
            try {
                Statement stmt = conn.createStatement();
                int i = stmt.executeUpdate(sql);
                if ( i > 0 )
                {
                    return true;
                }
                else 
                {
                    return false;
                }
            } catch (SQLException ex) {
                Logger.getLogger(DAOPhong.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
        return false;
    }
    public static boolean deletePhong (String maPhong)
    {
        ConnectDatabase deleteP = new ConnectDatabase();
        String sql = "delete from phong where maPhong = '"+maPhong+"'";
        Connection conn = deleteP.openConnection();
        if (conn != null )
        {
            try {
                Statement stmt = conn.createStatement();
                int i = stmt.executeUpdate(sql);
                if(i>0)
                {
                    return true;
                }
                else{
                    return false;
                }
            } catch (SQLException ex) {
                Logger.getLogger(DAOPhong.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }
    public static boolean updatePhong (ListPhong phong)
    {
        ConnectDatabase updatePhong = new ConnectDatabase();
        String sql = "update phong set "
                +"sucChua = " +phong.getSucChua()+", "
                +"soNguoiHienTai = "+phong.getSoNguoiHienTai()+", "
                +"tinhTrang = '"+phong.getTinhTrang()+"', "
                +"moTa = '"+phong.getMoTa()+"' "
                +"where maPhong = '"+phong.getMaPhong()+"'";
        Connection conn = updatePhong.openConnection();
        if ( conn != null)
        {
            try {
                Statement stmt = conn.createStatement();
                int i = stmt.executeUpdate(sql);
                if(i>0)
                {
                    return true;
                }
                else {
                    return false;
                }
            } catch (SQLException ex) {
                Logger.getLogger(DAOPhong.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false ;
    }

}
