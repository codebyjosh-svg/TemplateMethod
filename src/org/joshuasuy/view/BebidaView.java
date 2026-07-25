
package org.joshuasuy.view;

import java.util.List;

public class BebidaView {

    public void mostrarTitulo(String titulo) {
        System.out.println("=== " + titulo + " ===");
    }

    public void mostrarPasos(List<String> pasos) {
        for (String paso : pasos) {
            System.out.println(paso);
        }
        System.out.println();
    }
}
