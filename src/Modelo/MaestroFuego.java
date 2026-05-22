package Modelo;

public class MaestroFuego extends MaestroUnElemento implements IMaestroFuego {

    public MaestroFuego(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        super(nombre, nacion, genero, edad, estaVivo, energia);
    }

    public MaestroFuego(){
        super("Zuko","Fuego","Hombre",16,true,50);
    }


    @Override
    public void controlarFuego() {
        System.out.println(nombre + " usa: controlarFuego");
    }

    @Override
    public void lanzarBolaDeFuego() {
        System.out.println(nombre + " usa: lanzarBolaDeFuego");
    }

    @Override
    public void incinerar() {
        System.out.println(nombre + " usa: incinerar");
    }

    @Override
    public void rayo() {
        System.out.println(nombre + " usa: rayo");
    }

    @Override
    public void atacar() throws EnergiaInsuficienteException {
        if(energia < 10) throw new EnergiaInsuficienteException("Energia baja");
        energia -= 10;
        System.out.println(nombre + " usa: atacar");
    }
}