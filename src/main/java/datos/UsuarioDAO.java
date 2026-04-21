package datos;

import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/* gestionamos la identidad del usuario
* referencias que ayudaron + el codigo de la maestra.
* Patrón de diseño DAO: La guía completa. (s. f.). Medium. https://devcookies.medium.com/dao-design-pattern-the-complete-guide-f8246f227091
* */
public class UsuarioDAO {

    // Metodo para registrar un nuevo usuario
    public boolean registrarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre_usuario, correo, contrasena) VALUES (?, ?, ?)";

        // Cambiamos a conexionDAO.getConnection()
        try (Connection con = conexionDAO.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombreUsuario());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getContrasena());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    //  validar el inicio de sesión
    public Usuario validarLogin(String user, String pass) {
        Usuario usuarioEncontrado = null;
        // los nombres de columna deben ser id_us, nombre_usuario, correo
        String sql = "SELECT id_us, nombre_usuario, correo FROM usuario WHERE nombre_usuario = ? AND contrasena = ?";

        try (Connection con = conexionDAO.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuarioEncontrado = new Usuario();
                    // Usamos los setters de la clase Usuario
                    usuarioEncontrado.setIdUs(rs.getInt("id_us"));
                    usuarioEncontrado.setNombreUsuario(rs.getString("nombre_usuario"));
                    usuarioEncontrado.setCorreo(rs.getString("correo"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarioEncontrado;
    }
}