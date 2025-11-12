package com.fidness.gui;

import com.fidness.modelo.Ejercicio;
import com.fidness.modelo.Rutina;
import com.fidness.modelo.Usuario;
import com.fidness.negocio.GestionFidness;
import java.awt.*;
import javax.swing.*;
import java.util.List;

public class MainFrame extends JFrame {
    private GestionFidness gestion;
    private Usuario usuarioActual;
    
    private JComboBox<String> cmbCategorias;
    private JList<Ejercicio> listEjercicios;
    private DefaultListModel<Ejercicio> listModel;
    private JTextArea txtDetalles;
    private JTextField txtNombreRutina;
    private JButton btnCrearRutina;

    public MainFrame(GestionFidness gestion, Usuario usuario) {
        this.gestion = gestion;
        this.usuarioActual = usuario;
        
        setTitle("Fidness - Catálogo y Rutinas | Usuario: " + usuario.getNombreUsuario());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarCategorias();
        cargarEjercicios(null);
        
        setVisible(true);
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel pnlRutina = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        txtNombreRutina = new JTextField(20);
        btnCrearRutina = new JButton("Crear Nueva Rutina");
        
        pnlRutina.add(new JLabel("Nombre de Rutina (HU4):"));
        pnlRutina.add(txtNombreRutina);
        pnlRutina.add(btnCrearRutina);
        
        add(pnlRutina, BorderLayout.NORTH);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.5);
        
        JPanel pnlCatalogo = new JPanel(new BorderLayout(5, 5));
        
        JPanel pnlFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cmbCategorias = new JComboBox<>();
        pnlFiltro.add(new JLabel("Filtrar por Categoría (HU2):"));
        pnlFiltro.add(cmbCategorias);
        pnlCatalogo.add(pnlFiltro, BorderLayout.NORTH);
        
        listModel = new DefaultListModel<>();
        listEjercicios = new JList<>(listModel);
        pnlCatalogo.add(new JScrollPane(listEjercicios), BorderLayout.CENTER);
        
        splitPane.setLeftComponent(pnlCatalogo);
        
        txtDetalles = new JTextArea();
        txtDetalles.setEditable(false);
        txtDetalles.setLineWrap(true);
        txtDetalles.setWrapStyleWord(true);
        
        JPanel pnlDetalles = new JPanel(new BorderLayout());
        pnlDetalles.setBorder(BorderFactory.createTitledBorder("Detalles del Ejercicio (HU3)"));
        pnlDetalles.add(new JScrollPane(txtDetalles), BorderLayout.CENTER);
        
        splitPane.setRightComponent(pnlDetalles);
        
        add(splitPane, BorderLayout.CENTER);
        
        cmbCategorias.addActionListener(e -> filtrarEjercicios());
        
        listEjercicios.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                mostrarDetallesEjercicio();
            }
        });
        
        btnCrearRutina.addActionListener(e -> crearRutina());
    }

    
    private void cargarCategorias() {
        cmbCategorias.addItem("--- Todas las Categorías ---");
        List<String> categorias = gestion.obtenerCategorias();
        for (String categoria : categorias) {
            cmbCategorias.addItem(categoria);
        }
    }
    
    private void cargarEjercicios(String categoria) {
        listModel.clear();
        List<Ejercicio> ejercicios;
        
        if (categoria == null || categoria.startsWith("---")) {
            ejercicios = gestion.obtenerCatalogoCompleto();
        } else {
            ejercicios = gestion.obtenerEjerciciosPorCategoria(categoria);
        }
        
        for (Ejercicio ej : ejercicios) {
            listModel.addElement(ej);
        }
    }
    
    private void filtrarEjercicios() {
        String categoriaSeleccionada = (String) cmbCategorias.getSelectedItem();
        cargarEjercicios(categoriaSeleccionada);
        txtDetalles.setText("");
    }
    
    private void mostrarDetallesEjercicio() {
        Ejercicio ejercicioSeleccionado = listEjercicios.getSelectedValue();
        if (ejercicioSeleccionado != null) {
            txtDetalles.setText(ejercicioSeleccionado.mostrarDetalles());
            txtDetalles.setCaretPosition(0);
        }
    }
    
    private void crearRutina() {
        String nombre = txtNombreRutina.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre para la rutina.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Rutina nuevaRutina = gestion.crearRutina(nombre, usuarioActual);
            JOptionPane.showMessageDialog(this, 
                    "Rutina '" + nuevaRutina.getNombre() + "' creada exitosamente!", 
                    "Éxito (HU4)", JOptionPane.INFORMATION_MESSAGE);
            txtNombreRutina.setText("");
            
            
        } catch (RuntimeException ex) {
             JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Creación", JOptionPane.ERROR_MESSAGE);
        }
    }
}