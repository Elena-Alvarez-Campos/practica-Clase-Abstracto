public abstract class PagoPaypal extends metodoPago {
    //Atributos
    private String iname;
    //Constructor
    public PagoPaypal(String iname, String titular, double cantidad){
        super(titular,cantidad);
        this.iname=iname;
    }
    //Getters y setters
    public void setIname(String iname) {
        this.iname = iname;
    }
    public String getIname() {
        return iname;
    }
    //Métodos
    public abstract String payPal(String cantidad);
}
