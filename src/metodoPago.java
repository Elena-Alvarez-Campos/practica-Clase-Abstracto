public abstract class metodoPago {
    //atributos
    private String titular;
    private double cantidad;
    //Constructor
    public metodoPago(String titular,double cantidad){
        this.cantidad=cantidad;
        this.titular=titular;
    }
    //Getters y setters
    //Métodos
    @Override
    public String toString(){
        return "Nombre del titular: "+this.titular+" Cantidad: "+this.cantidad;
    }

    public abstract String procesarTransaccion(String preocesar);
}
