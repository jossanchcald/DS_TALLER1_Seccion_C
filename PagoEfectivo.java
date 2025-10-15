public class PagoEfectivo extends Pago{

    public boolean autorizar(){
        // Autorizar pago 
        return true;
    }

    public void realizarCobro(double monto){
        if (!autorizado) {
            // Evitar realizar la lógica de cobro
        }
        // Realizacion de cobro mediante Efectivo
    }

}






