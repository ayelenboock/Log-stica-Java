import java.util.ArrayList;
public abstract class Envio{
    // atributos para que las subclases puedan acceder
    protected ArrayList<Paquete> paquetes;
    protected int diasTranscurridos;
    protected boolean codigoEscaneado;

    //constructor
    public Envio(){
        this.paquetes= new ArrayList<>();//inicializamos una lista vacia
        this.diasTranscurridos=0; //el envio va a comenzar cuando llega al local
        this.codigoEscaneado=false; //esto es para saber si fue entregado en destino
    }
    // agregar paquetes segun el limite
    public void agregarPaquete(Paquete paq){
        if(paquetes.size() <3){
            paquetes.add(paq);
            paq.iniciarPreparacion(); // es para no preguntar y respetar la regla de Tell y que cambie de estado
        } else{
            System.out.println("Disculpa pero no se pueden enviar mas de 3 paquetes");
        }
    }
    // quiero simular que pasa el tiempo 
    public void pasarDias(int dias){
        this.diasTranscurridos += dias;
    }
    // aca quiero que cuando llegue a destino una persona lo entrega entonces "escanea el codigo" y cambia de estado
    public void escanearCodigoEntrega(){
        this.codigoEscaneado=true;
    }
    // para iniciar el viaje del envio
    public void iniciarRecorrido(){
        for (Paquete paq: paquetes){
            paq.salirAReparto(); // TELL
        }
    }
    //quiero que cuando pase el tiempo de entrega  se escanee el codigo se entrega el paquete
    public void entregarPaquete(){
        if(validarTiempoEscaneo()){
            for (Paquete paq: paquetes){
                paq.registrarEntrega();// cambie de estado diciendole
            }
            System.out.println("Envio entregado con exito");
        }else{
            System.out.println("Paquete en viaje");
        }
    }
    // que las subclases se calculen su costo
    public abstract double calcularCostoEnvio();
    // cada tipo de envio tiene diferentes tiempos para que llegue a destino
    public abstract boolean validarTiempoEscaneo();
}