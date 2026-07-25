
package org.joshuasuy.model;

import java.util.ArrayList;
import java.util.List;

public abstract class PreparadorBebida {

    private final List<String> registro = new ArrayList<>();

    public final void prepararBebida() {
        hervirAgua();
        prepararBaseInfusion();
        verterEnTaza();

        if (clienteQuiereCondimentos()) {
            agregarCondimentos();
        }

        registrar("¡Bebida lista!");
    }

    private void hervirAgua() {
        registrar("Hirviendo agua...");
    }

    private void verterEnTaza() {
        registrar("Sirviendo en la taza...");
    }

    protected abstract void prepararBaseInfusion();

    protected abstract void agregarCondimentos();

    protected boolean clienteQuiereCondimentos() {
        return true;
    }

    protected void registrar(String mensaje) {
        registro.add(mensaje);
    }

    public List<String> getRegistro() {
        return registro;
    }
}