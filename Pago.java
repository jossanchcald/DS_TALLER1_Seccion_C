public abstract class Pago {

    protected boolean autorizado;

    public abstract boolean autorizar();

    public abstract void realizarCobro(double monto);
}







