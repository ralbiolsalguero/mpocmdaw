package interfaces_metodospago;

public class PayPal implements MetodoPago{

   private String email;
   private double saldo;

   public PayPal(String email, double saldo){
       this.email = email;
       this.saldo = saldo;
   }


    @Override
    public boolean procesarPago(double monto) {
       boolean resultado = false;
       double totalConComision = monto * 1.02;
       if (totalConComision <= saldo){
           saldo -= totalConComision;
           resultado = true;
       }
        return resultado;
    }

    @Override
    public String obtenerDetalles() {
        return "PayPal ("+email+ ") | Saldo disponible: "+saldo+"€";
    }
}
