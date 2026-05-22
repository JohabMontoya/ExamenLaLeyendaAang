package Modelo;

public abstract class MaestroUnElemento extends Personaje {
    protected int nivelDeDominio;

    public MaestroUnElemento(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        super(nombre, nacion, genero, edad, estaVivo, energia);
        nivelDeDominio = 1;
    }

    public abstract void atacar() throws EnergiaInsuficienteException;

    public void incrementaNivelDominio(){
        if(nivelDeDominio<10)
            nivelDeDominio++;
    }

    public int getNivelDeDominio(){
        return nivelDeDominio;
    }
}