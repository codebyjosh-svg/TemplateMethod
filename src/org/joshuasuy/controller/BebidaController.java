
package org.joshuasuy.controller;

import org.joshuasuy.model.Cafe;
import org.joshuasuy.model.PreparadorBebida;
import org.joshuasuy.model.Te;
import org.joshuasuy.view.BebidaView;

public class BebidaController {

    private final BebidaView view;

    public BebidaController(BebidaView view) {
        this.view = view;
    }

    public void prepararCafe() {
        PreparadorBebida cafe = new Cafe();
        view.mostrarTitulo("Preparando café");
        cafe.prepararBebida();
        view.mostrarPasos(cafe.getRegistro());
    }

    public void prepararTe() {
        PreparadorBebida te = new Te();
        view.mostrarTitulo("Preparando té");
        te.prepararBebida();
        view.mostrarPasos(te.getRegistro());
    }
}