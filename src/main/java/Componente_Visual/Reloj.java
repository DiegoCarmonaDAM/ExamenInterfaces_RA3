/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Componente_Visual;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.JLabel;

/**
 *
 * @author Diego
 */
public class Reloj extends JLabel implements Serializable{

    private boolean formato24 = true; // por defecto 24h

    private final SimpleDateFormat sdf24h = new SimpleDateFormat("HH:mm:ss");
    private final SimpleDateFormat sdf12h = new SimpleDateFormat("hh:mm:ss a");

    public Reloj() {
        iniciarReloj();
    }

    private void iniciarReloj() {
        Timer timer = new Timer(true); // daemon

        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                actualizarHora();
            }
        }, 0, 1000); // se actualiza cada segundo
    }

    private void actualizarHora() {
        Date horaActual = new Date();

        if (formato24) {
            setText(sdf24h.format(horaActual));
        } else {
            setText(sdf12h.format(horaActual));
        }
    }

// Getter y setter del formato
    public boolean isFormato24() {
        return formato24;
    }

    public void setFormato24(boolean formato24) {
        this.formato24 = formato24;
    }

}
