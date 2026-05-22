package Modelo;

public class Avatar extends MaestroUnElemento
        implements IMaestroAgua, IMaestroTierra, IMaestroAire, IMaestroFuego {

    public Avatar(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        super(nombre,nacion,genero,edad,estaVivo,energia);
    }

    public Avatar(){
        super("Aang","Aire","Hombre",12,true, 50);
    }

    @Override public void controlarAgua(){ System.out.println( nombre + " usa: controlarAgua"); }
    @Override public void sangreControl(){ System.out.println( nombre + " usa: sangreControl"); }
    @Override public void sanar(){ System.out.println( nombre + " usa: sanar"); }
    @Override public void latigoDeAgua(){ System.out.println( nombre + " usa: latigoDeAgua"); }

    @Override public void controlarFuego(){ System.out.println( nombre + " usa: controlarFuego"); }
    @Override public void lanzarBolaDeFuego(){ System.out.println( nombre + " usa: lanzarBolaDeFuego"); }
    @Override public void incinerar(){ System.out.println( nombre + " usa: incinerar"); }
    @Override public void rayo(){ System.out.println( nombre + " usa: rayo"); }

    @Override public void controlarAire(){ System.out.println( nombre + " usa: controlarAire"); }
    @Override public void rafagaDeViento(){ System.out.println( nombre + " usa: rafagaDeViento"); }
    @Override public void escudoDeAire(){ System.out.println( nombre + " usa: escudoDeAire"); }

    @Override public void controlarTierra(){ System.out.println( nombre + " usa: controlarTierra"); }
    @Override public void levantarRoca(){ System.out.println( nombre + " usa: levantarRoca"); }
    @Override public void armaduraDeTierra(){ System.out.println( nombre + " usa: armaduraDeTierra"); }

    @Override
    public void atacar() throws EnergiaInsuficienteException {
        if(energia < 10) throw new EnergiaInsuficienteException("Energia baja");
        energia -= 10;
        System.out.println(nombre + " usa: atacar");
    }
}

