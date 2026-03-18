package trans_geo;

import java.util.Arrays;
import java.util.stream.Collectors;
import javax.swing.JTextPane;

public class Operacion {

    String[] message, message2;
    JTextPane operaciones;

    public Operacion() {
    }

    public void setLabel(JTextPane operaciones) {
        this.operaciones = operaciones;
    }

    public void setMessage(String[] message) {
        this.message = message;
    }

    public void getMessage() {
        operaciones.setText(Arrays.stream(message).collect(Collectors.joining()));
    }
}
