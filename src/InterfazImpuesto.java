import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class InterfazImpuesto extends JFrame {
    private BaseDatosVehiculo db = new BaseDatosVehiculo();

    private JTextField tfMarca = new JTextField(10);
    private JTextField tfLinea = new JTextField(10);
    private JTextField tfAnio = new JTextField(5);
    private DefaultListModel<Vehiculo> listModel = new DefaultListModel<>();
    private JList<Vehiculo> jlResultados = new JList<>(listModel);

    private JCheckBox cbPronto = new JCheckBox("Pronto pago (%)");
    private JTextField tfProntoPct = new JTextField("10", 5);

    private JCheckBox cbServicio = new JCheckBox("Servicio público (valor fijo)");
    private JTextField tfServicioValor = new JTextField("500000", 8);

    private JCheckBox cbTraslado = new JCheckBox("Traslado de cuenta (%)");
    private JTextField tfTrasladoPct = new JTextField("15", 5);

    private JTextArea taSalida = new JTextArea(10, 40);

    public InterfazImpuesto() {
        setTitle("Calculadora de Impuesto Vehicular");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel pBuscar = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridx = 0; c.gridy = 0; pBuscar.add(new JLabel("Marca:"), c);
        c.gridx = 1; pBuscar.add(tfMarca, c);
        c.gridx = 0; c.gridy = 1; pBuscar.add(new JLabel("Línea:"), c);
        c.gridx = 1; pBuscar.add(tfLinea, c);
        c.gridx = 0; c.gridy = 2; pBuscar.add(new JLabel("Año:"), c);
        c.gridx = 1; pBuscar.add(tfAnio, c);
        JButton btnBuscar = new JButton("Buscar");
        c.gridx = 0; c.gridy = 3; c.gridwidth = 2; pBuscar.add(btnBuscar, c);

        JPanel pResultados = new JPanel(new BorderLayout());
        pResultados.setBorder(BorderFactory.createTitledBorder("Resultados"));
        jlResultados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pResultados.add(new JScrollPane(jlResultados), BorderLayout.CENTER);

        JPanel pDescuentos = new JPanel(new GridBagLayout());
        pDescuentos.setBorder(BorderFactory.createTitledBorder("Descuentos"));
        GridBagConstraints d = new GridBagConstraints();
        d.insets = new Insets(4, 4, 4, 4);
        d.gridx = 0; d.gridy = 0; pDescuentos.add(cbPronto, d);
        d.gridx = 1; pDescuentos.add(new JLabel("%:"), d);
        d.gridx = 2; pDescuentos.add(tfProntoPct, d);

        d.gridx = 0; d.gridy = 1; pDescuentos.add(cbServicio, d);
        d.gridx = 1; pDescuentos.add(new JLabel("Valor:"), d);
        d.gridx = 2; pDescuentos.add(tfServicioValor, d);

        d.gridx = 0; d.gridy = 2; pDescuentos.add(cbTraslado, d);
        d.gridx = 1; pDescuentos.add(new JLabel("%:"), d);
        d.gridx = 2; pDescuentos.add(tfTrasladoPct, d);

        JButton btnCalcular = new JButton("Calcular impuesto");

        taSalida.setEditable(false);
        taSalida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel left = new JPanel(new BorderLayout(8, 8));
        left.add(pBuscar, BorderLayout.NORTH);
        left.add(pResultados, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout(8, 8));
        right.add(pDescuentos, BorderLayout.NORTH);
        right.add(btnCalcular, BorderLayout.CENTER);
        right.add(new JScrollPane(taSalida), BorderLayout.SOUTH);

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.EAST);

        pack();
        setLocationRelativeTo(null);

        btnBuscar.addActionListener(e -> accionBuscar());
        btnCalcular.addActionListener(e -> accionCalcular());

        jlResultados.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Vehiculo v = jlResultados.getSelectedValue();
                if (v != null) {
                    taSalida.setText(v.toString() + "\\n\\nSelecciona descuentos y pulsa 'Calcular impuesto'.\\n");
                }
            }
        });
    }

    private void accionBuscar() {
        String marca = tfMarca.getText();
        String linea = tfLinea.getText();
        Integer anio = null;
        try {
            String s = tfAnio.getText().trim();
            if (!s.isEmpty()) anio = Integer.parseInt(s);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Año inválido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        List<Vehiculo> res = db.buscar(marca, linea, anio);
        listModel.clear();
        if (res.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron vehículos.", "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (Vehiculo v : res) listModel.addElement(v);
        }
    }

    private void accionCalcular() {
        Vehiculo v = jlResultados.getSelectedValue();
        if (v == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un vehículo.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean aplicaPronto = cbPronto.isSelected();
        double prontoPct = 0;
        if (aplicaPronto) {
            try { prontoPct = Double.parseDouble(tfProntoPct.getText()); }
            catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Porcentaje inválido.", "Error", JOptionPane.ERROR_MESSAGE); return; }
        }

        boolean aplicaServ = cbServicio.isSelected();
        double servValor = 0;
        if (aplicaServ) {
            try { servValor = Double.parseDouble(tfServicioValor.getText()); }
            catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Valor inválido.", "Error", JOptionPane.ERROR_MESSAGE); return; }
        }

        boolean aplicaTras = cbTraslado.isSelected();
        double trasPct = 0;
        if (aplicaTras) {
            try { trasPct = Double.parseDouble(tfTrasladoPct.getText()); }
            catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this, "Porcentaje inválido.", "Error", JOptionPane.ERROR_MESSAGE); return; }
        }

        try {
            CalculadoraImpuesto.Resultado res = CalculadoraImpuesto.calcular(
                    v.getValorComercial(), aplicaPronto, prontoPct,
                    aplicaServ, servValor, aplicaTras, trasPct
            );
            taSalida.setText(res.toString());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Regla de negocio", JOptionPane.WARNING_MESSAGE);
        }
    }
}
