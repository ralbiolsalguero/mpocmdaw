package interfaces_metodospago;

import java.util.ArrayList;

public class Main {

    public static void realizarCobro(MetodoPago metodo, double cantidad){
        System.out.println("Intentando cobrar "+cantidad +"€ mediante "+metodo.obtenerDetalles());
        if (metodo.procesarPago(cantidad)){
            System.out.println("Pago aprobado: "+metodo.obtenerDetalles());
        } else{
            System.out.println("Pago rechazado");
        }
    }

    public static void main(String[] args) {

        ArrayList<MetodoPago> metodos = new ArrayList<>();

        metodos.add(new TargetaCredito("94798474",20));
        metodos.add(new PayPal("usuario@usuario.com",202));
        metodos.add(new TrasferenciaBancaria("ES9283792879783982398"));

        for(MetodoPago m : metodos){
            realizarCobro(m, 200);
        }

    }
}
