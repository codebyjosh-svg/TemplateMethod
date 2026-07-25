
package org.joshuasuy.system;

import org.joshuasuy.controller.BebidaController;
import org.joshuasuy.view.BebidaView;

/**
 *
 * @author joshua
 */
public class Main {
      public static void main(String[] args) throws Exception {
    System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
    
        BebidaView view = new BebidaView();
        BebidaController controller = new BebidaController(view);

        controller.prepararCafe();
        controller.prepararTe();
    }
}

