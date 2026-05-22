package Modelo;

public class Personaje {
    protected String nombre;
    protected String nacion;
    protected String genero;
    protected int edad;
    protected boolean estaVivo;
    protected int energia;

    public Personaje(String nombre, String nacion, String genero, int edad, boolean estaVivo, int energia){
        this.nombre = nombre;
        this.nacion = nacion;
        this.genero = genero;
        this.edad = edad;
        this.estaVivo = estaVivo;
        this.energia = energia;
    }

    public Personaje(){
        nombre = "Manolo Manolin";
        nacion = "Majadahonda";
        genero = "Desconocido";
        edad = 41;
        estaVivo = false;
        energia = 50;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }

    public void setNacion(String nacion){
        this.nacion = nacion;
    }
    public String getNacion(){
        return nacion;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public int getEdad(){
        return edad;
    }

    public void setEstaVivo(boolean estaVivo){
        this.estaVivo = estaVivo;
    }
    public boolean getEstavivo(){
        return estaVivo;
    }

    public int getEnergia(){
        return energia;
    }
    public void setEnergia(int energia){
        this.energia = energia;
    }

    @Override
    public String toString(){
        return nombre + nacion + genero + edad + estaVivo + energia ;
    }
}