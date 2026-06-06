import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        //creamos una lista para los envios
        ArrayList<Envio> envios =new ArrayList<>();
        // inicializar paquetes
        Paquete paq1=new Paquete(1,2.5,"Bariloche");
        Paquete paq2 =new Paquete (2,5,"Dina Huapi");
        Paquete paq3= new Paquete(3,4.5,"Bolson");
        Paquete paq4= new Paquete(4,15.3,"EEUU");
        Paquete paq5= new Paquete(5,1.3,"Pilcaniyeu");
        Paquete paq6= new Paquete(6,15.3,"España");
        // voy a crear un envio express
        Envio envioExpress= new EnvioExpress();
        envioExpress.agregarPaquete(paq1);
        envioExpress.agregarPaquete(paq2);
        envioExpress.agregarPaquete(paq3);
        envioExpress.agregarPaquete(paq5);// este no se puede agregar por el limite

        //Quiero "agregar" el envio internacional 
        Envio envioInternacional =new EnvioInternacional();
        envioInternacional.agregarPaquete(paq4);
        envioInternacional.agregarPaquete(paq6);

        //voy a probar agregar los envios a la lista
        envios.add(envioExpress);
        envios.add(envioInternacional);

        System.out.println("------------");
        System.out.println("Recorrer estado del envio express");
        envioExpress.iniciarRecorrido();
        System.out.println("Estado del paquete 1 : "+ paq1.getEstado());

        //hacemos que pasen los dias
        envioExpress.pasarDias(2);
        System.out.println("pasaron 2 dias ");
        //Hacemos que el paquete llego a destino y  escaneado
        envioExpress.escanearCodigoEntrega();
        System.out.println("se escaneo el codigo en el punto de entrega");
        envioExpress.entregarPaquete();
        System.out.println("Estado paquete 1 : "+ paq1.getEstado());
        // quiero ver los otros paquetes
        System.out.println("------------");
        System.out.println("Recorrer estado del envio express");
        
        System.out.println("Paquete  : "+paq5.getNumGuia()+ " estado  "+paq5.getEstado());
        // quiero ver el paquete internacional
        System.out.println("------------");
        System.out.println("Recorrer estado del envio internacional");
        envioInternacional.iniciarRecorrido();
        System.out.println("Estado del paquete 4 : "+ paq4.getEstado());

        //hacemos que pasen los dias
        envioInternacional.pasarDias(25);
        //Hacemos que el paquete llego a destino y  escaneado
        envioInternacional.escanearCodigoEntrega();
        // voy a mostrar el estado del paquete internacional 4
        System.out.println("Estado paquete 4 : "+ paq4.getEstado());
        //se escanea al llegar a destino
        envioInternacional.entregarPaquete();
        // quiero ver los otros paquetes
        System.out.println("------------");
        //mostrar el nuevo estado 
        System.out.println("Estado del paquete 4 : "+ paq4.getEstado());
        System.out.println("------------");
        double costopaq6 =envioInternacional.calcularCostoEnvio();
        System.out.println("El costo de envio del paquete 6 es de $: "+costopaq6);
    }
}


       