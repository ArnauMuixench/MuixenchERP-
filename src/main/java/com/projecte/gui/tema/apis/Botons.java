package com.projecte.gui.tema.apis;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Botons {
    private Botons() {}

    public static JButton crearBoto(String text, String nomIcona, Color fons, Color fonsHover, Color textNormal, Color textHover) {
        JButton boto = crearBase(text);

        configurarHover(boto, nomIcona, fons, fonsHover, textNormal, textHover);

        return boto;
    }

    public static JButton botoPrimari(String text, String nomIcona) {
        return crearBoto(text, nomIcona, ColorsUI.PRIMARI, ColorsUI.PRIMARI_HOVER, ColorsUI.TEXT_CLAR, ColorsUI.TEXT_FOSC);
    }

    public static JButton botoSecundari(String text, String nomIcona) {
        return crearBoto(text, nomIcona, ColorsUI.SECUNDARI, ColorsUI.SECUNDARI_HOVER, ColorsUI.TEXT_FOSC, ColorsUI.TEXT_CLAR);
    }

    public static JButton botoPerillos(String text, String nomIcona) {
        return crearBoto(text, nomIcona, ColorsUI.PERILLOS, ColorsUI.PERILLOS_HOVER, ColorsUI.TEXT_CLAR, ColorsUI.TEXT_FOSC);
    }

    public static JButton botoExit(String text, String nomIcona) {
        return crearBoto(text, nomIcona, ColorsUI.EXIT, ColorsUI.EXIT_HOVER, ColorsUI.TEXT_CLAR, ColorsUI.TEXT_FOSC);
    }

    public static JButton botoBarraEines(String text, String nomIcona) {
        JButton boto = crearBase(text);

        configurarBase(boto, false);

        boto.setContentAreaFilled(false);
        boto.setOpaque(true);
        boto.setBorderPainted(false);
        boto.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ColorsUI.BORDA), BorderFactory.createEmptyBorder(4, 8, 4, 8)));

        return boto;
    }

    private static void configurarBase(JButton boto) {
        configurarBase(boto, true);
    }

    private static void configurarBase(JButton boto, boolean botoNormal) {
        boto.setFocusPainted(false);
        boto.setFocusable(false);
        boto.setHorizontalTextPosition(SwingConstants.RIGHT);
        boto.setVerticalTextPosition(SwingConstants.CENTER);
        boto.setIconTextGap(8);
        boto.setMargin(new Insets(6, 12, 6, 12));
        boto.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        if (botoNormal) {
            boto.setBorder(BorderFactory.createLineBorder(ColorsUI.BORDA));
            boto.setPreferredSize(new Dimension(150, 38));
        }
    }

    private static JButton crearBase(String text) {
        JButton boto = new JButton(text);

        TemaUI.aplicarBoto(boto);

        boto.setToolTipText(text);

        return boto;
    }

    private static void configurarHover(
            JButton boto,
            String nomIcona,
            Color fonsNormal,
            Color fonsHover,
            Color colorNormal,
            Color colorHover) {

        boto.setBackground(fonsNormal);
        boto.setForeground(colorNormal);
        boto.setIcon(Icones.carregar(nomIcona, 22, colorNormal));

        boto.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                boto.setBackground(fonsHover);
                boto.setForeground(colorHover);
                boto.setIcon(Icones.carregar(nomIcona, 22, colorHover));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boto.setBackground(fonsNormal);
                boto.setForeground(colorNormal);
                boto.setIcon(Icones.carregar(nomIcona, 22, colorNormal));
            }
        });
    }
}
