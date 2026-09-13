package com.projecte.gui.tema.apis;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.apache.batik.transcoder.TranscoderException;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.ImageTranscoder;

public final class Icones {
    private static final Map<String, ImageIcon> CACHE = new HashMap<>();
    private static String DIRECTORI = "/icones/";

    private Icones() {}

    /*
    * @param nomFitxer Nom del fitxer ()
    * */

    public static ImageIcon carregar(String nomFitxer, int mida) {
        String clau = nomFitxer + "_" + mida;

        return CACHE.computeIfAbsent(clau, k -> crearIcona(nomFitxer, mida));
    }

    public static ImageIcon carregar(String nomFitxer, int mida, Color color) {
        String clau = nomFitxer + "_" + mida + "_" + color.getRGB();

        return CACHE.computeIfAbsent(clau, k -> crearIcona(nomFitxer, mida, color));
    }

    private static ImageIcon crearIcona(String nomFitxer, int mida) {
        if (nomFitxer.toLowerCase().endsWith(".svg")) {
            return crearIconaSVG(nomFitxer, mida);
        }

        return crearIconaPNG(nomFitxer, mida);
    }

    private static ImageIcon crearIconaPNG(String nomFitxer, int mida) {
        URL recurs = Icones.class.getResource(DIRECTORI + nomFitxer);

        if (recurs == null) {
            throw new IllegalArgumentException("No s'ha trobat la icona: " + nomFitxer);
        }

        ImageIcon original = new ImageIcon(recurs);

        Image escalada = original.getImage().getScaledInstance(mida, mida, Image.SCALE_SMOOTH);

        return new ImageIcon(escalada);
    }

    private static ImageIcon crearIconaSVG(String nomFitxer, int mida) {
        URL recurs = Icones.class.getResource(DIRECTORI + nomFitxer);

        if (recurs == null) {
            throw new IllegalArgumentException("No s'ha trobat la icona: " + nomFitxer);
        }

        try {
            BufferedImage[] resultat = new BufferedImage[1];

            ImageTranscoder transcoder = new ImageTranscoder() {
                @Override
                public BufferedImage createImage(int amplada, int alsada) {
                    return new BufferedImage(amplada, alsada, BufferedImage.TYPE_INT_ARGB);
                }

                @Override
                public void writeImage(BufferedImage image, TranscoderOutput transcoderOutput) throws TranscoderException {
                    resultat[0] = image;
                }
            };

            transcoder.addTranscodingHint(ImageTranscoder.KEY_WIDTH, (float) mida);
            transcoder.addTranscodingHint(ImageTranscoder.KEY_HEIGHT, (float) mida);

            TranscoderInput input = new TranscoderInput(recurs.toString());
            transcoder.transcode(input, null);

            return new ImageIcon(resultat[0]);
        }  catch (Exception ex) {
            throw new IllegalArgumentException("No s'ha pogut carregar la icona SVG: " + nomFitxer + ex);
        }
    }

    private static ImageIcon crearIcona(String nomFitxer, int mida, Color color) {
        if (nomFitxer.toLowerCase().endsWith(".svg")) {
            return crearIconaSVG(nomFitxer, mida, color);
        }

        return crearIconaPNG(nomFitxer, mida, color);
    }

    private static ImageIcon crearIconaPNG(String nomFitxer, int mida, Color color) {
        URL recurs = Icones.class.getResource(DIRECTORI + nomFitxer);

        if (recurs == null) {
            throw new IllegalArgumentException("No s'ha trobat la icona: " + nomFitxer);
        }

        ImageIcon original = new ImageIcon(recurs);
        Image escalada = original.getImage().getScaledInstance(mida, mida, Image.SCALE_SMOOTH);
        BufferedImage resultat = new BufferedImage(mida, mida, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g2 = resultat.createGraphics();

        g2.drawImage(escalada, 0, 0, null);
        g2.dispose();

        int colorRGB = color.getRGB();

        for (int y = 0; y < mida; y++) {
            for (int x = 0; x < mida; x++) {
                int pixel = resultat.getRGB(x, y);
                int alpha = (pixel >> 24) & 0xFF;

                if (alpha == 0) {
                    continue;
                }

                int nouPixel = (alpha << 24) | (colorRGB & 0x00FFFFFF);

                resultat.setRGB(x, y, nouPixel);
            }
        }

        return new ImageIcon(resultat);
    }

    private static ImageIcon crearIconaSVG(String nomFitxer, int mida, Color color) {
        URL recurs = Icones.class.getResource(DIRECTORI + nomFitxer);

        if (recurs == null) {
            throw new IllegalArgumentException("No s'ha trobat la icona: " + nomFitxer);
        }

        try {
            BufferedImage[] resultat = new BufferedImage[1];

            ImageTranscoder transcoder = new ImageTranscoder() {
                @Override
                public BufferedImage createImage(int amplada, int alsada) {
                    return new BufferedImage(amplada, alsada, BufferedImage.TYPE_INT_ARGB);
                }

                @Override
                public void writeImage(BufferedImage image, TranscoderOutput transcoderOutput) throws TranscoderException {
                    resultat[0] = image;
                }
            };

            transcoder.addTranscodingHint(ImageTranscoder.KEY_WIDTH, (float) mida);
            transcoder.addTranscodingHint(ImageTranscoder.KEY_HEIGHT, (float) mida);

            TranscoderInput input = new TranscoderInput(recurs.toString());

            transcoder.transcode(input, null);

            BufferedImage imatge = resultat[0];

            int colorRGB = color.getRGB();

            for (int y = 0; y < mida; y++) {
                for (int x = 0; x < mida; x++) {
                    int pixel = imatge.getRGB(x, y);

                    int alpha = (pixel >> 24) & 0xFF;

                    if (alpha == 0) {
                        continue;
                    }

                    int nouPixel = (alpha << 24) | (colorRGB & 0x00FFFFFF);

                    imatge.setRGB(x, y, nouPixel);
                }
            }

            return new ImageIcon(imatge);
        } catch (Exception ex) {
            throw new IllegalArgumentException("No s'ha pogut carregar la icona SVG: " + nomFitxer + ex);
        }
    }
}
