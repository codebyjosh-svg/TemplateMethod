
abstract class Pago {

// Método plantilla
final void procesarPago() {
    validarDatos();
    realizarPago();
    generarComprobante();
}

void validarDatos() {
    System.out.println("Validando datos...");
}

void generarComprobante() {
    System.out.println("Generando comprobante...");
}

// Métodos que cambian
abstract void realizarPago();

}

class PagoTarjeta extends Pago {
@Override
void realizarPago() {
System.out.println("Pagando con tarjeta (número y CVV)");
}
}

class PagoPayPal extends Pago {
@Override
void realizarPago() {
System.out.println("Pagando con PayPal (correo y contraseña)");
}
}

public class Main {
public static void main(String[] args) {
Pago pago1 = new PagoTarjeta();
pago1.procesarPago();

    System.out.println("-----");

    Pago pago2 = new PagoPayPal();
    pago2.procesarPago();
} 

}

