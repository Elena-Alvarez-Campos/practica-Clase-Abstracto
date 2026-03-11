public abstract class PagoTarjeta extends metodoPago {
    //Atributos
    private int numeroTarjeta;
    //Constructor
    public PagoTarjeta(int numeroTarjeta,String titular, double cantidad){
        super (titular, cantidad);
        this.numeroTarjeta=numeroTarjeta;
    }
    //Getters y setters
    public void setNumeroTarjeta(int numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }
    public int getNumeroTarjeta() {
        return numeroTarjeta;
    }
    //Métodos
    //public abstract int metodoAbstracto(int numeroTarjeta);

}
