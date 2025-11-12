package com.ri.ui;

import com.ri.dao.FuncionarioDAO;
import com.ri.dao.FuncionarioDAOImpl;
import com.ri.exception.DAOException;
import com.ri.model.Funcionario;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class FuncionarioDialog extends JDialog {
    private JTextField txtNumero, txtNombres, txtApellidos, txtDireccion, txtTelefono, txtFecha;
    private JComboBox<ComboItem> cbTipoDocumento, cbEstadoCivil;
    private JComboBox<String> cbSexo;  // ← AGREGADO
    private JButton btnGuardar, btnCancelar;
    private Funcionario funcionario;
    private boolean saved = false;
    private FuncionarioDAO dao = new FuncionarioDAOImpl();

    public FuncionarioDialog(Frame owner, String title, Funcionario f, List<ComboItem> tipos, List<ComboItem> estados) {
        super(owner, title, true);
        this.funcionario = f != null ? f : new Funcionario();
        initComponents(tipos, estados);
        if (f != null) loadData(f);
        pack();
        setLocationRelativeTo(owner);
    }

    private void initComponents(List<ComboItem> tipos, List<ComboItem> estados) {
        setLayout(new BorderLayout());
        JPanel pnl = new JPanel(new GridLayout(0,2,8,8));
        pnl.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        cbTipoDocumento = new JComboBox<>();
        for (ComboItem it : tipos) cbTipoDocumento.addItem(it);

        txtNumero = new JTextField();
        txtNombres = new JTextField();
        txtApellidos = new JTextField();

        cbSexo = new JComboBox<>(new String[]{"M", "F"});

        txtFecha = new JTextField();
        cbEstadoCivil = new JComboBox<>();
        for (ComboItem it : estados) cbEstadoCivil.addItem(it);
        txtDireccion = new JTextField();
        txtTelefono = new JTextField();

        pnl.add(new JLabel("Tipo documento:")); pnl.add(cbTipoDocumento);
        pnl.add(new JLabel("Número:")); pnl.add(txtNumero);
        pnl.add(new JLabel("Nombres:")); pnl.add(txtNombres);
        pnl.add(new JLabel("Apellidos:")); pnl.add(txtApellidos);
        pnl.add(new JLabel("Sexo:")); pnl.add(cbSexo); // ← AGREGADO
        pnl.add(new JLabel("Fecha Nac (YYYY-MM-DD):")); pnl.add(txtFecha);
        pnl.add(new JLabel("Estado Civil:")); pnl.add(cbEstadoCivil);
        pnl.add(new JLabel("Dirección:")); pnl.add(txtDireccion);
        pnl.add(new JLabel("Teléfono:")); pnl.add(txtTelefono);

        add(pnl, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        botones.add(btnGuardar); botones.add(btnCancelar);
        add(botones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> onSave());
        btnCancelar.addActionListener(e -> onCancel());
    }

    private void loadData(Funcionario f) {
        for (int i=0;i<cbTipoDocumento.getItemCount();i++){
            if (cbTipoDocumento.getItemAt(i).getId().equals(f.getTipoDocumentoId())) cbTipoDocumento.setSelectedIndex(i);
        }
        txtNumero.setText(f.getNumeroDocumento());
        txtNombres.setText(f.getNombres());
        txtApellidos.setText(f.getApellidos());

        if (f.getSexo() != null) cbSexo.setSelectedItem(f.getSexo());

        if (f.getFechaNacimiento()!=null) txtFecha.setText(f.getFechaNacimiento().toString());
        for (int i=0;i<cbEstadoCivil.getItemCount();i++){
            if (cbEstadoCivil.getItemAt(i).getId().equals(f.getEstadoCivilId())) cbEstadoCivil.setSelectedIndex(i);
        }
        txtDireccion.setText(f.getDireccion());
        txtTelefono.setText(f.getTelefono());
    }

    private void onSave() {
        if (txtNumero.getText().trim().isEmpty() || txtNombres.getText().trim().isEmpty() || txtApellidos.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Número, nombres y apellidos son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            funcionario.setTipoDocumentoId(((ComboItem)cbTipoDocumento.getSelectedItem()).getId());
            funcionario.setNumeroDocumento(txtNumero.getText().trim());
            funcionario.setNombres(txtNombres.getText().trim());
            funcionario.setApellidos(txtApellidos.getText().trim());

            funcionario.setSexo(cbSexo.getSelectedItem().toString());

            funcionario.setDireccion(txtDireccion.getText().trim());
            funcionario.setTelefono(txtTelefono.getText().trim());
            funcionario.setEstadoCivilId(((ComboItem)cbEstadoCivil.getSelectedItem()).getId());

            String fecha = txtFecha.getText().trim();
            if (!fecha.isEmpty()) {
                funcionario.setFechaNacimiento(LocalDate.parse(fecha));
            } else {
                funcionario.setFechaNacimiento(null);
            }

            if (funcionario.getId() == null) {
                dao.crear(funcionario);
            } else {
                dao.actualizar(funcionario);
            }
            saved = true;
            dispose();
        } catch (DateTimeParseException dt) {
            JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Use YYYY-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (DAOException ex) {
            JOptionPane.showMessageDialog(this, "Error guardando funcionario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onCancel() {
        saved = false;
        dispose();
    }

    public boolean isSaved() { return saved; }

    public static class ComboItem {
        private Integer id;
        private String label;
        public ComboItem(Integer id, String label){ this.id = id; this.label = label; }
        public Integer getId(){ return id; }
        public String toString(){ return label; }
    }
}
