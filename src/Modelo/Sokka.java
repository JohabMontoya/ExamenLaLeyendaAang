package Modelo;

public class Sokka extends Personaje {

    public Sokka(){
        super("Sokka", "Agua", "Hombre", 16, true, 50);
    }

    public Sokka(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        super(nombre, nacion, genero, edad, estaVivo, energia);
    }

    public void boomerang(){
        System.out.println("Sokka usa: boomerang");
    }

    public void estrategia(){
        System.out.println("Sokka usa: estrategia");
    }

    public void atacar() throws EnergiaInsuficienteException {
        if(energia < 10) throw new EnergiaInsuficienteException("Energia baja");
        energia -= 10;
        System.out.println(nombre + " usa: atacar (boomerang)");
    }
}