package edu.jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaJdbcDAO {
    private final String url;
    private final String user;
    private final String password;

    public PersonaJdbcDAO(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public void initTable() throws SQLException {
        String ddl = "CREATE TABLE IF NOT EXISTS personas (" +
                "id BIGSERIAL PRIMARY KEY, " +
                "nombre VARCHAR(100) NOT NULL, " +
                "edad INT" +
                ")";
        try (Connection c = getConnection(); Statement s = c.createStatement()) {
            s.execute(ddl);
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public Persona add(String nombre, Integer edad) throws SQLException {
        String sql = "INSERT INTO personas(nombre, edad) VALUES (?, ?) RETURNING id";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            if (edad != null) ps.setInt(2, edad); else ps.setNull(2, Types.INTEGER);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    long id = rs.getLong(1);
                    return new Persona(id, nombre, edad);
                } else {
                    throw new SQLException("No se pudo obtener id después del insert");
                }
            }
        }
    }

    public List<Persona> findAll() throws SQLException {
        String sql = "SELECT id, nombre, edad FROM personas ORDER BY id";
        List<Persona> lista = new ArrayList<>();
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Persona(rs.getLong(1), rs.getString(2), rs.getInt(3)));
            }
        }
        return lista;
    }

    public List<Persona> findByName(String nombre) throws SQLException {
        String sql = "SELECT id, nombre, edad FROM personas WHERE nombre = ?";
        List<Persona> lista = new ArrayList<>();
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Persona(rs.getLong(1), rs.getString(2), rs.getInt(3)));
                }
            }
        }
        return lista;
    }

    public int updateEdad(Long id, Integer nuevaEdad) throws SQLException {
        String sql = "UPDATE personas SET edad = ? WHERE id = ?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (nuevaEdad != null) ps.setInt(1, nuevaEdad); else ps.setNull(1, Types.INTEGER);
            ps.setLong(2, id);
            return ps.executeUpdate();
        }
    }

    public int deleteById(Long id) throws SQLException {
        String sql = "DELETE FROM personas WHERE id = ?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate();
        }
    }
}
