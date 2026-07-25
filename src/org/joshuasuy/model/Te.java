
package org.joshuasuy.model;

public class Te extends PreparadorBebida {

    @Override
    protected void prepararBaseInfusion() {
        registrar("Sumergiendo la bolsita de té...");
    }

    @Override
    protected void agregarCondimentos() {
        registrar("Agregando limón...");
    }

    @Override
    protected boolean clienteQuiereCondimentos() {
        return false;
    }
}