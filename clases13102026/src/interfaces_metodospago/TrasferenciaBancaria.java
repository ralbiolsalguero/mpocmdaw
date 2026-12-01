package interfaces_metodospago;

public class TrasferenciaBancaria implements MetodoPago{
    private String iban;

    public TrasferenciaBancaria(String iban){
        this.iban = iban;
    }

    @Override
    public boolean procesarPago(double monto) {
        return false;
    }

    @Override
    public String obtenerDetalles() {
        return "Transferencia Bancaria (IBAN"+iban+")";
    }
}
