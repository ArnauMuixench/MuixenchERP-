package com.projecte.gui.tema;

import com.projecte.gui.tema.apis.ColorsUI;

import javax.swing.*;
import java.awt.*;

/*
* @param JTextField amb suport per a mostrar un text d'ajuda quan el camp està buit
*/

public class PlaceHolderTextField extends JTextField {
    private String placeHolder;

    private static final int PADDING_PLACEHOLDER = 2;

    public PlaceHolderTextField(String placeHolder) {
        this(0, placeHolder);
    }

    public PlaceHolderTextField(int columnes, String placeHolder) {
        super(columnes);
        this.placeHolder = placeHolder;
    }

    public void setPlaceHolder(String placeHolder) {
        this.placeHolder = placeHolder;
        repaint();
    }

    public String getPlaceHolder() {
        return placeHolder;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (placeHolder == null || placeHolder.isEmpty() || !getText().isEmpty() || isFocusOwner()) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(ColorsUI.PLACE_HOLDER);
        g2.setFont(getFont().deriveFont(Font.ITALIC));
        Insets insets = getInsets();
        FontMetrics fm = g2.getFontMetrics();
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(placeHolder, insets.left + PADDING_PLACEHOLDER, y);
        g2.dispose();
    }
}
