// ============================================================
// PATRON DE COMPORTAMIENTO: Strategy
// Permite cambiar el algoritmo que usa un objeto en tiempo de ejecucion.
// En vez de if/else gigantes, cada variante es su propia clase.
// ============================================================

// Interfaz de la Estrategia: define el contrato que deben cumplir
// todas las estrategias de pago
interface EstrategiaPago {
    void pagar(double monto);
    String getNombreMetodo();
}

// Estrategias concretas: cada una implementa el algoritmo a su manera

class PagoEfectivo implements EstrategiaPago {
    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " en efectivo.");
        System.out.println("Por favor entregue el dinero al cajero.");
    }

    @Override
    public String getNombreMetodo() {
        return "Efectivo";
    }
}

class PagoTarjetaCredito implements EstrategiaPago {
    private String numeroTarjeta;

    public PagoTarjetaCredito(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public void pagar(double monto) {
        String numeroOculto = "**** **** **** " + numeroTarjeta.substring(numeroTarjeta.length() - 4);
        System.out.println("Pagando $" + monto + " con tarjeta de credito.");
        System.out.println("Tarjeta: " + numeroOculto);
        System.out.println("Procesando pago... Aprobado!");
    }

    @Override
    public String getNombreMetodo() {
        return "Tarjeta de Credito";
    }
}

class PagoTransferencia implements EstrategiaPago {
    private String cbu;

    public PagoTransferencia(String cbu) {
        this.cbu = cbu;
    }

    @Override
    public void pagar(double monto) {
        System.out.println("Pagando $" + monto + " por transferencia bancaria.");
        System.out.println("CBU destino: " + cbu);
        System.out.println("La acreditacion puede demorar hasta 24hs.");
    }

    @Override
    public String getNombreMetodo() {
        return "Transferencia Bancaria";
    }
}

// Contexto: es la clase que "usa" la estrategia
// No sabe como se paga, solo sabe que hay una estrategia de pago
class Carrito {
    private EstrategiaPago estrategiaPago;
    private double total;

    public Carrito(double total) {
        this.total = total;
    }

    // Permite cambiar la estrategia en cualquier momento (tiempo de ejecucion)
    public void setEstrategiaPago(EstrategiaPago estrategia) {
        this.estrategiaPago = estrategia;
    }

    public void realizarPago() {
        if (estrategiaPago == null) {
            System.out.println("Error: no se selecciono metodo de pago.");
            return;
        }
        System.out.println("Metodo elegido: " + estrategiaPago.getNombreMetodo());
        estrategiaPago.pagar(total);
    }

    public double getTotal() {
        return total;
    }
}

public class PatronComportamiento_Strategy {
    public static void main(String[] args) {
        System.out.println("=== PATRON DE COMPORTAMIENTO: Strategy ===\n");

        Carrito carrito = new Carrito(1500.00);
        System.out.println("Total a pagar: $" + carrito.getTotal());
        System.out.println();

        // El usuario elige pagar en efectivo
        System.out.println("--- El usuario elige Efectivo ---");
        carrito.setEstrategiaPago(new PagoEfectivo());
        carrito.realizarPago();

        System.out.println();

        // El usuario cambia de opinion y paga con tarjeta (cambio en tiempo de ejecucion)
        System.out.println("--- El usuario cambia a Tarjeta de Credito ---");
        carrito.setEstrategiaPago(new PagoTarjetaCredito("1234567890123456"));
        carrito.realizarPago();

        System.out.println();

        // El usuario elige transferencia
        System.out.println("--- El usuario elige Transferencia ---");
        carrito.setEstrategiaPago(new PagoTransferencia("0000003100012345678901"));
        carrito.realizarPago();

        System.out.println("\n--- El Carrito nunca cambio, solo cambio la estrategia ---");
        System.out.println("Para agregar 'Pago con Cripto', solo creamos una nueva clase,");
        System.out.println("no modificamos Carrito ni las otras estrategias.");
    }
}
