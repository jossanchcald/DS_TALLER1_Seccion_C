public class PagoPayPal extends Pago{
    
    public boolean autorizar(){
        // Autorizar pago (En este caso verifica el login)
        return true;
    }

    public void realizarCobro(double monto){
        if (!autorizado) {
            // Evitar realizar la lógica de cobro
        }
        // Realizacion de cobro mediante PayPal
    }
    
}









