/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.tds.econolearn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author douglas
 */
public class Conexao {
    
    private static final String URL = "jdbc:mysql://localhost:3306/econolearn";
    private static final String USER = "root";
    private static final String PASSWORD = "senha123";
    
    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
    
    
}
