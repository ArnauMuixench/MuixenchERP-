package com.projecte.gui.tema;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Botons {
    private Botons() {}

    public static JButton crearBoto(String text, String nomIcona) {
        JButton boto = new JButton(text);
        TemaUI.aplicarBoto(boto);

        boto.setIcon(Icones.carregar(nomIcona, 22));
        configurarBase(boto);

        boto.setToolTipText(text);

        return boto;
    }

    public static JButton botoPrimari(String text, String nomIcona) {
        JButton boto = crearBoto(text, nomIcona);

        configurarHoverFons(boto, ColorsUI.PRIMARI, ColorsUI.PRIMARI_HOVER);
        configurarHoverText(boto, ColorsUI.TEXT_CLAR, ColorsUI.TEXT_FOSC);

        return boto;
    }

    public static JButton botoSecundari(String text, String nomIcona) {
        JButton boto = crearBoto(text, nomIcona);

        configurarHoverFons(boto, ColorsUI.SECUNDARI, ColorsUI.SECUNDARI_HOVER);
        configurarHoverText(boto, ColorsUI.TEXT_FOSC, ColorsUI.TEXT_CLAR);

        return boto;
    }

    public static JButton botoPerillos(String text, String nomIcona) {
        JButton boto = crearBoto(text, nomIcona);

        configurarHoverFons(boto, ColorsUI.PERILLOS, ColorsUI.PERILLOS_HOVER);
        configurarHoverText(boto, ColorsUI.TEXT_CLAR, ColorsUI.TEXT_FOSC);

        return boto;
    }

    public static JButton botoExit(String text, String nomIcona) {
        JButton boto = crearBoto(text, nomIcona);

        configurarHoverFons(boto, ColorsUI.EXIT, ColorsUI.EXIT_HOVER);
        configurarHoverText(boto, ColorsUI.TEXT_CLAR, ColorsUI.TEXT_FOSC);

        return boto;
    }

    public static JButton botoBarraEines(String text, String nomIcona) {
        JButton boto = crearBoto(text, nomIcona);

        boto.setContentAreaFilled(false);
        boto.setOpaque(true);
        boto.setBorderPainted(false);
        boto.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ColorsUI.BORDA), BorderFactory.createEmptyBorder(4, 8, 4, 8)));

        return boto;
    }

    private static void configurarBase(JButton boto) {
        boto.setFocusPainted(false);
        boto.setFocusable(false);
        boto.setHorizontalTextPosition(SwingConstants.RIGHT);
        boto.setVerticalTextPosition(SwingConstants.CENTER);
        boto.setIconTextGap(8);
        boto.setMargin(new Insets(6, 12, 6, 12));
        boto.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boto.setBorder(BorderFactory.createLineBorder(ColorsUI.BORDA));
        boto.setPreferredSize(new Dimension(150, 38));


    }

    private static void configurarHoverFons(JButton boto, Color normal, Color hover) {
        boto.setBackground(normal);

        boto.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent me) {
                boto.setBackground(hover);
            }

            @Override
            public void mouseExited(MouseEvent me) {
                boto.setBackground(normal);
            }
        });
    }

    private static void configurarHoverText(JButton boto, Color normal, Color hover) {
        boto.setForeground(normal);

        boto.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent me) {
                boto.setForeground(hover);
            }

            @Override
            public void mouseExited(MouseEvent me) {
                boto.setForeground(normal);
            }
        });
    }
}
