import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AlumnoDAO {
    private Connection conn;
    public AlumnoDAO() {
        conn = Conexion.getConnection();
    }
    public void insertar(Alumno alumno) {
        String sql = "INSERT INTO Alumno (id_alumno, nombres, apellidos, grado) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, alumno.getId_alumno());
            stmt.setString(2, alumno.getNombres());
            stmt.setString(3, alumno.getApellidos());
            stmt.setString(4, alumno.getGrado());
            stmt.executeUpdate();
            System.out.println("Alumno insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar alumno: " + e.getMessage());
        }
    }
    public void listar() {
        String sql = "SELECT * FROM Alumno";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id_alumno") + " - " +
                                rs.getString("nombres") + " " +
                                rs.getString("apellidos") + " - " +
                                rs.getString("grado")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al listar alumnos: " + e.getMessage());
        }
    }
    public void actualizar(Alumno alumno) {
        String sql = "UPDATE alumno SET nombres=? WHERE id_alumno=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, alumno.getNombres());
            ps.setInt(2, alumno.getId_alumno());
            ps.executeUpdate();
            System.out.println("Alumno actualizado correctamente!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void eliminar(int idAlumno) {
        String sql = "DELETE FROM Alumno WHERE id_alumno = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idAlumno);
            stmt.executeUpdate();
            System.out.println("Alumno eliminado.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar alumno: " + e.getMessage());
        }
    }
}