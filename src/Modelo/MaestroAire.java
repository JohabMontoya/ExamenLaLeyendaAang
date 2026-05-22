package Modelo;

public class MaestroAire extends MaestroUnElemento implements IMaestroAire {

    public MaestroAire(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        super(nombre, nacion, genero, edad, estaVivo, energia);
    }

    @Override
    public void controlarAire() {
        System.out.println(nombre + " usa: controlarAire");
    }

    @Override
    public void rafagaDeViento() {
        System.out.println(nombre + " usa: rafagaDeViento");
    }

    @Override
    public void escudoDeAire() {
        System.out.println(nombre + " usa: escudoDeAire");
    }

    @Override
    public void atacar() throws EnergiaInsuficienteException {
        if(energia < 10) throw new EnergiaInsuficienteException("Energia baja");
        energia -= 10;
        System.out.println(nombre + " usa: atacar");
    }
}