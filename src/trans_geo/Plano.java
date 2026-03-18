package trans_geo;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class Plano {

    private JPanel p;
    private int ancho;
    private int alto;
    Graphics2D g;
    private int x;
    private int y;

    public Plano() {
    }

    public void setPanel(JPanel p) {
        this.p = p;
        ancho = p.getWidth();
        alto = p.getHeight();
        g = (Graphics2D) p.getGraphics();
    }

    public Graphics2D getGraphics() {
        return g;
    }

    public void dibujarPlano() {
        //Metodo para dibujar la cuadrícula del plano
        g.setColor(new Color(0, 0, 255, 75));
        //líneas verticales Y a partir del centro positivo
        for (int i = alto / 2 + 20; i < alto; i += 20) {
            //drawline(x1,y1,x2,y2)
            g.drawLine(i, 0, i, ancho);
        }
        //verticales Y negativas
        for (int i = alto / 2 - 20; i > 0; i -= 20) {
            g.drawLine(i, 0, i, ancho);
        }
        //horizontales X positivas
        for (int i = ancho / 2 - 20; i > 0; i -= 20) {
            g.drawLine(0, i, ancho, i);
        }
        //horizontales X negativas
        for (int i = ancho / 2 + 20; i < ancho; i += 20) {
            g.drawLine(0, i, alto, i);
        }

        //Dibujar las lineas del plano
        g.setColor(Color.BLACK);
        g.drawLine(alto / 2, 0, alto / 2, ancho);
        g.drawLine(0, ancho / 2, alto, ancho / 2);

        //Metodo para dibujar las lineas de los ejes
        //verticales Y negativas
        for (int i = alto / 2; i > 0; i -= 20) {
            g.drawLine(i, alto / 2 - 5, i, alto / 2 + 5);
        }
        //verticales Y positivas
        for (int i = ancho / 2; i < ancho; i += 20) {
            g.drawLine(i, alto / 2 - 5, i, alto / 2 + 5);
        }
        //horizontales X positivas
        for (int i = 10; i < alto / 2; i += 20) {
            g.drawLine(ancho / 2 - 5, i, ancho / 2 + 5, i);
        }
        //horizontales X negativas
        for (int i = alto / 2; i < alto; i += 20) {
            g.drawLine(ancho / 2 - 5, i, ancho / 2 + 5, i);
        }

        //Metodo para dibujar las etiquetas de las marcas
        g.setColor(Color.DARK_GRAY);
        //eje y positivo
        for (int i = alto / 2 - 15, j = 1; i > 15; i -= 20, j++) {
            //drawString(string, x, y)
            g.drawString(String.valueOf(j), ancho / 2 + 10, i);
        }
        //eje y negativo
        for (int i = alto / 2 + 25, j = -1; i < alto; i += 20, j--) {
            g.drawString(String.valueOf(j), ancho / 2 + 10, i);
        }
        //eje x positivo
        for (int i = ancho / 2 + 20, j = 1; i < ancho; i += 20, j++) {
            g.drawString(String.valueOf(j), i, alto / 2 + 20);
        }
        for (int i = ancho / 2 - 25, j = -1; i > 0; i -= 20, j--) {
            g.drawString(String.valueOf(j), i, alto / 2 + 20);
        }

        //metodo para dibujar las etiquetas de los ejes
        g.drawString("Eje X", ancho - 40, alto / 2 - 10);
        g.drawString("Eje Y", ancho / 2 + 30, 20);

        //dibuja punto en origen
        g.setColor(Color.RED);
        g.fillOval(ancho / 2, alto / 2 - 6, 7, 7);

        //dibuja etiqueta Origen
        g.setColor(Color.DARK_GRAY);
        g.drawString("Origen", ancho / 2 + 2, alto / 2 - 5);
    }

    public void linea(int x1, int y1, int x2, int y2, Color c) {
        g.setColor(c);
        g.setStroke(new BasicStroke(1));

        //drawLine(x1,y1,x2,y2)
        //ancho / 2 + x1*20, ancho / 2 + x2*20
        g.drawLine(ancho / 2 + x1 * 20, (alto / 2 - y1 * 20 + 5) - 5, ancho / 2 + x2 * 20, (alto / 2 - y2 * 20 + 5) - 5);
    }

    public void lineapunteada(int x1, int y1, int x2, int y2, Color c) {
        // Define el grosor y el patrón punteado
        g.setColor(c);

        float[] dashPattern = {10, 10};
        g.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, dashPattern, 0));

        g.drawLine(ancho / 2 + x1 * 20 + 5, (alto / 2 - y1 * 20 + 5) - 10, ancho / 2 + x2 * 20 + 5, (alto / 2 - y2 * 20 + 5) - 10);

    }

    public void punto(int x, int y, Color c) {
        this.x = x;
        this.y = y;

        g.setColor(c);
        //x,y, width,height
        g.fillOval((ancho / 2 + x * 20) - 3, (alto / 2 - y * 20) - 3, 7, 7);
    }

    public void puntoString(String p, Color c) {
        g.setColor(c);
        g.drawString(p, ancho / 2 + x * 20 + 2, alto / 2 - y * 20 - 5);
    }

    public void string(String s, int x, int y, Color c) {
        g.setColor(c);
        g.drawString(s, ancho / 2 + x * 20 + 2, alto / 2 - y * 20 - 10);
    }
}
