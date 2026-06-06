public class Paquete {
    //atributos de la clase , privados para proteger su información.
    private int numGuia;
    private double peso;
    private String destino;
    private String estado;
    
   //Constructor
    public Paquete(int numGuia,double peso,String destino){
        this.numGuia=numGuia;
        this.peso=peso;
        this.destino=destino;
        this.estado="Recibido";  // estado por defecto
    }
    //el paquete cumpla con la regla del don´t ask
    
    public void iniciarPreparacion(){
        if(this.estado.equals("Recibido")){
            this.estado="En preparacion";
        }
    }
    public void salirAReparto(){
        if(this.estado.equals("En preparacion")){
            this.estado="En Reparto";
        }
    }
    public void registrarEntrega(){
        if(this.estado.equals("En Reparto")){
            this.estado="Entregado";
        }
    }
    // metodos para que puedan acceder a la lectura "getters"
    public int getNumGuia(){
        return numGuia;
    }
    public double getPeso(){
        return peso;
    }
    public String getDestino(){
        return destino;
    }
    public String getEstado(){
        return estado;
    }
}