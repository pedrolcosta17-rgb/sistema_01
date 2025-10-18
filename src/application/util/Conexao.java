package application.util;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class Conexao {
	private static final String URL = "jdbc:mysql://localhost:3306/supermercado";
	private static final String USUARIO = "root";
	private static final String SENHA = "Pedrolucasswol12";
	
	public static Connection getConnection() throws Exception{
		return DriverManager.getConnection(URL,USUARIO,SENHA);
	}
}
