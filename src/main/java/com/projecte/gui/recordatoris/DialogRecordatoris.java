package com.projecte.gui.recordatoris;

import com.projecte.classes.recordatoris.Recordatori;
import com.projecte.configuracio.servei.ServeiRecordatoris;
import com.projecte.gui.models.TaulaRecordatoris;
import com.projecte.gui.tema.render.RendererRecordatoris;
import com.projecte.gui.tema.apis.*;
import com.projecte.gui.util.Navegador;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DialogRecordatoris extends JDialog {
    private final ServeiRecordatoris serveiRecordatoris;

    private JLabel etiquetaInfo;
    private JTable taula;
    private TaulaRecordatoris model;

    private JButton botoTancar;

    public DialogRecordatoris(Frame propietari, ServeiRecordatoris serveiRecordatoris) {
        super(propietari, "Recordatoris", true);

        etiquetaInfo = new JLabel();
        TemaUI.aplicarEtiqueta(etiquetaInfo);
        etiquetaInfo.setHorizontalAlignment(SwingConstants.CENTER);

        this.serveiRecordatoris = serveiRecordatoris;

        inicialitzarComponents();
        configurarTaula();
        configurarFinestra();
        configurarLayout();
        configurarEvents();
        carregarRecordatoris();

        TemaUI.aplicarDialog(this);

        getRootPane().setDefaultButton(botoTancar);

        setVisible(true);
    }

    private void inicialitzarComponents() {
        model = new TaulaRecordatoris(new ArrayList<>());
        taula = new JTable(model);

        botoTancar = Botons.botoSecundari("Tancar", "tancarSessio.svg");
    }

    private void configurarFinestra() {
        setSize(MidesUI.DIALOG_MITJA);
        setLocationRelativeTo(getOwner());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void configurarLayout() {
        setLayout(new BorderLayout(10, 10));

        JLabel titol = new JLabel("Recordatoris d'entrega", Icones.carregar("recordatori.svg", 24, Color.BLACK), JLabel.LEFT);

        titol.setHorizontalAlignment(SwingConstants.CENTER);
        TemaUI.aplicarEtiqueta(titol);
        titol.setFont(FontsUI.TITOL);

        JPanel panellNord = new JPanel(new BorderLayout());
        panellNord.add(titol, BorderLayout.NORTH);
        panellNord.add(etiquetaInfo, BorderLayout.SOUTH);

        JScrollPane scroll = Taules.scroll(taula);

        JPanel panellSud = Panells.botonsFlow(FlowLayout.RIGHT, botoTancar);
        panellSud.add(botoTancar);

        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(panellNord, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panellSud, BorderLayout.SOUTH);
    }

    private void configurarEvents() {
        botoTancar.addActionListener(e -> dispose());
    }

    private void carregarRecordatoris() {
        List<Recordatori> recordatoris = serveiRecordatoris.obtenirRecordatoris();
        model.actualitzar(recordatoris);
        etiquetaInfo.setText("Hi ha " + recordatoris.size() + " entregues que necessiten atenció");
    }

    private void configurarTaula() {
        taula.setDefaultRenderer(Object.class, new RendererRecordatoris());
        taula.setRowHeight(32);
        taula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taula.setFillsViewportHeight(true);

        for (int i = 0; i < model.getColumnCount(); i++) {
            taula.getColumnModel().getColumn(i).setPreferredWidth(model.ampladaColumna(i));
        }

        taula.setShowGrid(false);
        taula.setIntercellSpacing(new Dimension(0, 0));
        taula.setAutoCreateRowSorter(true);
        taula.getTableHeader().setReorderingAllowed(false);
        taula.getTableHeader().setResizingAllowed(false);
    }
}
