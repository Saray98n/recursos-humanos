package com.ri.dao;

import com.ri.model.Funcionario;
import com.ri.exception.DAOException;
import com.ri.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FuncionarioDAOImpl implements FuncionarioDAO {
    @Override
    public void crear(Funcionario f) throws DAOException {
        String sql = "INSERT INTO Funcionario (id_tipo_documento, numero_documento, nombres, apellidos, sexo, fecha_nacimiento, direccion, telefono, id_estado_civil) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, f.getTipoDocumentoId());
            ps.setString(2, f.getNumeroDocumento());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setString(5, f.getSexo());
            ps.setDate(6, f.getFechaNacimiento() != null ? Date.valueOf(f.getFechaNacimiento()) : null);
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            if (f.getEstadoCivilId() != null) ps.setInt(9, f.getEstadoCivilId()); else ps.setNull(9, Types.INTEGER);

            int affected = ps.executeUpdate();
            if (affected == 0) throw new DAOException("Crear funcionario falló.");

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) f.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new DAOException("Error creando funcionario: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Funcionario f) throws DAOException {
        String sql = "UPDATE Funcionario SET id_tipo_documento=?, numero_documento=?, nombres=?, apellidos=?, sexo=?, fecha_nacimiento=?, direccion=?, telefono=?, id_estado_civil=? WHERE id_funcionario=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, f.getTipoDocumentoId());
            ps.setString(2, f.getNumeroDocumento());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setString(5, f.getSexo());
            ps.setDate(6, f.getFechaNacimiento() != null ? Date.valueOf(f.getFechaNacimiento()) : null);
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            if (f.getEstadoCivilId() != null) ps.setInt(9, f.getEstadoCivilId()); else ps.setNull(9, Types.INTEGER);
            ps.setInt(10, f.getId());

            int affected = ps.executeUpdate();
            if (affected == 0) throw new DAOException("Actualizar funcionario falló.");
        } catch (SQLException e) {
            throw new DAOException("Error actualizando funcionario: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws DAOException {
        String sql = "DELETE FROM Funcionario WHERE id_funcionario=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int affected = ps.executeUpdate();
            if (affected == 0) throw new DAOException("Eliminar funcionario falló.");
        } catch (SQLException e) {
            throw new DAOException("Error eliminando funcionario: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Funcionario> listar() throws DAOException {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Funcionario";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id_funcionario"));
                f.setTipoDocumentoId(rs.getInt("id_tipo_documento"));
                f.setNumeroDocumento(rs.getString("numero_documento"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setSexo(rs.getString("sexo"));
                Date d = rs.getDate("fecha_nacimiento");
                if (d != null) f.setFechaNacimiento(d.toLocalDate());
                f.setDireccion(rs.getString("direccion"));
                f.setTelefono(rs.getString("telefono"));
                Integer ec = rs.getInt("id_estado_civil");
                if (!rs.wasNull()) f.setEstadoCivilId(ec);
                lista.add(f);
            }
        } catch (SQLException e) {
            throw new DAOException("Error listando: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Optional<Funcionario> obtenerPorId(int id) throws DAOException {
        String sql = "SELECT * FROM Funcionario WHERE id_funcionario = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Funcionario f = new Funcionario();
                    f.setId(rs.getInt("id_funcionario"));
                    f.setTipoDocumentoId(rs.getInt("id_tipo_documento"));
                    f.setNumeroDocumento(rs.getString("numero_documento"));
                    f.setNombres(rs.getString("nombres"));
                    f.setApellidos(rs.getString("apellidos"));
                    f.setSexo(rs.getString("sexo"));
                    Date d = rs.getDate("fecha_nacimiento");
                    if (d != null) f.setFechaNacimiento(d.toLocalDate());
                    f.setDireccion(rs.getString("direccion"));
                    f.setTelefono(rs.getString("telefono"));
                    Integer ec = rs.getInt("id_estado_civil");
                    if (!rs.wasNull()) f.setEstadoCivilId(ec);
                    return Optional.of(f);
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new DAOException("Error obteniendo: " + e.getMessage(), e);
        }
    }
}
