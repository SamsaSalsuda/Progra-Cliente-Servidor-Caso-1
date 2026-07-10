package dao;

import conexion.Conexion;
import dominio.Equipo;
import interfaces.IEquipo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EquipoDAO implements IEquipo {

    @Override
    public Equipo consultarPorCodigo(String codigo) {
        String sql = "SELECT codigo, nombre, marca, numero_serie, estado FROM equipo WHERE codigo = ?";
        try (Connection con = Conexion.getConnection()) {
            if (con == null) {
                throw new RuntimeException("No se pudo conectar a la base de datos.");
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, codigo);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return null;
                    }
                    return new Equipo(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getString("numero_serie"),
                            rs.getString("estado")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }
}
