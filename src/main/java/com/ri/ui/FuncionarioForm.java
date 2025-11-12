package com.ri.ui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.ri.dao.FuncionarioDAO;
import com.ri.dao.FuncionarioDAOImpl;
import com.ri.exception.DAOException;
import com.ri.model.Funcionario;
import com.ri.ui.FuncionarioDialog.ComboItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FuncionarioForm extends JFrame {
    private FuncionarioDAO dao = new FuncionarioDAOImpl();
    private JTable table;
    private DefaultTableModel model;
    private List<ComboItem> tipos, estados;

    public FuncionarioForm() {
        initLookAndFeel();
        setTitle("Gestión de Funcionarios - Roller Speed");
        setSize(1000,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID","TipoDoc","Documento","Nombres","Apellidos","Sexo","Fecha Nac","EstadoCivil","Teléfono","Dirección"}, 0) {
            public boolean isCellEditable(int row, int column){ return false; }
        };
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel pnlButtons = new JPanel();
        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnRefrescar = new JButton("Refrescar");
        pnlButtons.add(btnNuevo); pnlButtons.add(btnEditar); pnlButtons.add(btnEliminar); pnlButtons.add(btnRefrescar);
        add(pnlButtons, BorderLayout.SOUTH);

        btnRefrescar.addActionListener(e -> cargarTabla());
        btnNuevo.addActionListener(e -> crearFuncionario());
        btnEditar.addActionListener(e -> editarFuncionario());
        btnEliminar.addActionListener(e -> eliminarFuncionario());

        try {
            cargarCombos();
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error cargando datos de apoyo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        cargarTabla();
    }

    private void initLookAndFeel() {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            System.err.println("Error setting FlatLaf: " + e.getMessage());
        }
    }

    private void cargarCombos() throws DAOException {
        tipos = new ArrayList<>();
        estados = new ArrayList<>();
       
        try (Connection con = com.ri.util.DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id_tipo_documento, nombre FROM TipoDocumento");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) tipos.add(new ComboItem(rs.getInt(1), rs.getString(2)));
        } catch (SQLException e) {
            throw new DAOException("Error cargando tipos de documento: " + e.getMessage(), e);
        }
        try (Connection con = com.ri.util.DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id_estado_civil, nombre FROM EstadoCivil");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) estados.add(new ComboItem(rs.getInt(1), rs.getString(2)));
        } catch (SQLException e) {
            throw new DAOException("Error cargando estados civiles: " + e.getMessage(), e);
        }
    }

    private void cargarTabla() {
        try {
            List<Funcionario> lista = dao.listar();
            model.setRowCount(0);
            for (Funcionario f : lista) {
                String tipoLabel = lookupLabel(tipos, f.getTipoDocumentoId());
                String estadoLabel = lookupLabel(estados, f.getEstadoCivilId());
                model.addRow(new Object[]{ f.getId(), tipoLabel, f.getNumeroDocumento(), f.getNombres(), f.getApellidos(), f.getSexo(), f.getFechaNacimiento(), estadoLabel, f.getTelefono(), f.getDireccion() });
            }
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar funcionarios: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String lookupLabel(List<ComboItem> list, Integer id) {
        if (id == null) return "";
        for (ComboItem it : list) if (it.getId().equals(id)) return it.toString();
        return "";
    }

    private void crearFuncionario() {
        Funcionario f = new Funcionario();
        FuncionarioDialog dlg = new FuncionarioDialog(this, "Crear Funcionario", f, tipos, estados);
        dlg.setVisible(true);
        if (dlg.isSaved()) cargarTabla();
    }

    private void editarFuncionario() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Seleccione un registro."); return; }
        int id = (int) table.getValueAt(row, 0);
        try {
            Optional<Funcionario> opt = dao.obtenerPorId(id);
            if (opt.isPresent()) {
                Funcionario f = opt.get();
                FuncionarioDialog dlg = new FuncionarioDialog(this, "Editar Funcionario", f, tipos, estados);
                dlg.setVisible(true);
                if (dlg.isSaved()) cargarTabla();
            }
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void eliminarFuncionario() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Seleccione un registro."); return; }
        int id = (int) table.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar funcionario ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.eliminar(id);
                cargarTabla();
            } catch (DAOException e) {
                JOptionPane.showMessageDialog(this, "Error eliminando: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FuncionarioForm().setVisible(true);
        });
    }
}
