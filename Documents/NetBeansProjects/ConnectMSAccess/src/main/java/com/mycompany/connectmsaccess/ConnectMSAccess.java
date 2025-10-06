/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.connectmsaccess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author CL3-PC11
 */
public class ConnectMSAccess {

    public static Connection conn() {

        try {
            String url = "jdbc:ucanaccess://C://Users//CL3-PC11//Documents//Database2.accdb";
            return DriverManager.getConnection(url);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }

        return null;
    }
}
