package Modelo;

public class MaestroTierra extends MaestroUnElemento implements IMaestroTierra {

    public MaestroTierra(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        super(nombre, nacion, genero, edad, estaVivo, energia);
    }

    public MaestroTierra(){
        super("Toph","Tierra","Mujer",12,true,50);
    }

    @Override
    public void controlarTierra() {
        System.out.println(nombre + " usa: controlarTierra");
    }

    @Override
    public void levantarRoca() {
        System.out.println(nombre + " usa: levantarRoca");
    }

    @Override
    public void armaduraDeTierra() {
        System.out.println(nombre + " usa: armaduraDeTierra");
    }

    @Override
    public void atacar() throws EnergiaInsuficienteException {
        if(energia < 10) throw new EnergiaInsuficienteException("Energia baja");
        energia -= 10;
        System.out.println(nombre + " usa: atacar");
    }
}