package com.projecte.gui.tema;

import javax.swing.*;
import java.awt.*;

import static com.formdev.flatlaf.util.HiDPIUtils.repaint;

public class PlaceHolderPasswordField extends JPasswordField {
    private String placeHolder;

    public PlaceHolderPasswordField(String placeHolder) {
        this.placeHolder = placeHolder;
    }

    public PlaceHolderPasswordField(int columnes, String placeHolder) {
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

        if (placeHolder == null
                || placeHolder.isEmpty()
                || getPassword().length > 0
                || isFocusOwner()) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setColor(ColorsUI.PLACE_HOLDER);
        g2.setFont(getFont().deriveFont(Font.ITALIC));

        Insets insets = getInsets();
        FontMetrics fm = g2.getFontMetrics();

        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

        g2.drawString(placeHolder, insets.left + 2, y);

        g2.dispose();
    }
}
