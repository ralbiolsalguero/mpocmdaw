package interfaces_metodospago;

public interface MetodoPago {
    boolean procesarPago(double monto);
    String obtenerDetalles();
}