public class EnvioEstandar extends Envio{
    @Override
    public double calcularCostoEnvio(){
        double totalPeso=0;
        for(Paquete paq:paquetes){
            totalPeso+=paq.getPeso();
        }
        //este es el calculo del precio 
        return totalPeso = 25000 +(totalPeso *1.1);
    }
    @Override
    public boolean validarTiempoEscaneo(){
        return codigoEscaneado &&(diasTranscurridos >= 5 && diasTranscurridos <= 14);
    }
}