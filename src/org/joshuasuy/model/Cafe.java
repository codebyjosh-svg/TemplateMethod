
package org.joshuasuy.model;

public class Cafe extends PreparadorBebida {

    @Override
    protected void prepararBaseInfusion() {
        registrar("Colando el café filtrado...");
    }

    @Override
    protected void agregarCondimentos() {
        registrar("Agregando azúcar y leche...");
    }
}