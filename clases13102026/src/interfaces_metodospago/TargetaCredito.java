package interfaces_metodospago;

public class TargetaCredito implements MetodoPago {

    private String numeroTarjeta;
    private double limiteDisponible;

    public TargetaCredito(String numeroTarjeta, double limiteDisponible) {
        this.numeroTarjeta = numeroTarjeta;
        this.limiteDisponible = limiteDisponible;
    }

    @Override
    public boolean procesarPago(double monto) {
        boolean resultado = false;
        if (monto <= limiteDisponible) {
            limiteDisponible -= monto;
            resultado = true;
        }
        return resultado;
    }

    @Override
    public String obtenerDetalles() {
        String numeroTarjeta = "8764567890987654";
        String ultimosDigitos = numeroTarjeta.substring(numeroTarjeta.length() - 4);
        return "Targeta de Crédito (**** " + ultimosDigitos+ ") | Limite restante: "+limiteDisponible+"€" ;
    }
}
