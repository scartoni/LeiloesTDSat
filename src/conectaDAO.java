
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */
public class conectaDAO {
    
    public Connection connectDB(){
        Connection conn = null;
        
        try {
        
            String usuario = System.getenv("LEILOES_MYSQL_USUARIO");
            String senha = System.getenv("LEILOES_MYSQL_SENHA");
            if (usuario == null || usuario.isBlank() || senha == null || senha.isBlank()) {
                throw new SQLException("Configure LEILOES_MYSQL_USUARIO e LEILOES_MYSQL_SENHA.");
            }
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/uc11_antoniel_leiloes?sslMode=REQUIRED&serverTimezone=America/Sao_Paulo",
                    usuario, senha);
            
        } catch (SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ConectaDAO" + erro.getMessage());
        }
        return conn;
    }
    
}
