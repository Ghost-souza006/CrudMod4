
package br.ulbra.DAO;

import br.ulbra.config.ConnectionFactory;
import com.mysql.jdbc.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class UsuarioDAO {
   Connection con;
public UsuarioDAO() throws SQLException {
con = ConnectionFactory.getConnection();
}

public boolean checkLogin(String email, String senha) {
PreparedStatement stmt = null;
ResultSet rs = null;
boolean check = false;
try {
    
stmt = con.prepareStatement("SELECT * FROM tbusuarios WHERE emailUsu = ? and senhaUsu = ?");

stmt.setString(1, email);
stmt.setString(2, senha);
rs = stmt.executeQuery();
if (rs.next()) {
check = true;
}
} catch (SQLException ex) {
JOptionPane.showMessageDialog(null, ex.getMessage());
} finally {
ConnectionFactory.closeConnection(con, stmt, rs);
}
return check;
}
}

  


    
    

