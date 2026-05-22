package Modelo;

public class MaestroAgua extends MaestroUnElemento implements IMaestroAgua {

    public MaestroAgua(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        super(nombre, nacion, genero, edad, estaVivo, energia);
    }

    public MaestroAgua(){
        super("Katara","Agua","Mujer",14,true,50);
    }

    @Override
    public void controlarAgua() {
        System.out.println(nombre + " usa: controlarAgua");
    }

    @Override
    public void sangreControl() {
        System.out.println(nombre + " usa: sangreControl");
    }

    @Override
    public void sanar() {
        System.out.println(nombre + " usa: sanar");
    }

    @Override
    public void latigoDeAgua() {
        System.out.println(nombre + " usa: latigoDeAgua");
    }

    @Override
    public void atacar() throws EnergiaInsuficienteException {
        if(energia < 10) throw new EnergiaInsuficienteException("Energia baja");
        energia -= 10;
        System.out.println(nombre + " usa: atacar");
    }
}