package Modelo;

import java.io.*;
import java.util.*;

public class Main {

    static ArrayList<Personaje> personajes = new ArrayList<>();
    static String ARCHIVO = "personajes.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n1. Crear Personaje");
            System.out.println("2. Guardar y Salir");
            System.out.println("3. Cargar Datos");
            System.out.println("4. Atacar con un personaje");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion){
                case 1:
                    crearPersonaje(sc);
                    break;
                case 2:
                    guardarDatos();
                    System.out.println("Datos guardados");
                    System.out.println("Adiós");
                    break;
                case 3:
                    cargarDatos();
                    break;
                case 4:
                    menuAtaque(sc);
                    break;
            }
        } while(opcion != 2);
    }

    static void menuAtaque(Scanner sc){
        if(personajes.isEmpty()){
            System.out.println("No hay personajes.");
            return;
        }

        while(true){
            System.out.println("\n--- PERSONAJES ---");
            for(int i=0; i<personajes.size(); i++){
                Personaje p = personajes.get(i);
                System.out.println((i+1) + ". " + p.getNombre() + " (" + p.getClass().getSimpleName() + ") Energia: " + p.getEnergia());
            }
            System.out.println("0. Volver al menu");

            System.out.print("Selecciona personaje: ");
            int op = sc.nextInt();
            sc.nextLine();

            if(op == 0) return;
            if(op < 1 || op > personajes.size()){
                System.out.println("Opcion invalida");
                continue;
            }

            Personaje p = personajes.get(op-1);
            try{
                if(p instanceof MaestroAgua) ((MaestroAgua)p).atacar();
                else if(p instanceof MaestroTierra) ((MaestroTierra)p).atacar();
                else if(p instanceof MaestroFuego) ((MaestroFuego)p).atacar();
                else if(p instanceof MaestroAire) ((MaestroAire)p).atacar();
                else if(p instanceof Avatar) ((Avatar)p).atacar();
                else if(p instanceof Sokka) ((Sokka)p).atacar();
            } catch (EnergiaInsuficienteException e){
                System.out.println("El maestro necesita descansar y meditar");
            }
        }
    }

    static void crearPersonaje(Scanner sc){
        System.out.print("Es Maestro? (s/n): ");
        String esMaestro = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Nacion: ");
        String nacion = sc.nextLine();
        System.out.print("Genero: ");
        String genero = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        System.out.print("Esta vivo? (true/false): ");
        boolean vivo = sc.nextBoolean();
        System.out.print("Energia: ");
        int energia = sc.nextInt();
        sc.nextLine();

        if(esMaestro.equalsIgnoreCase("s")){
            System.out.println("Tipo de maestro:");
            System.out.println("1. Agua");
            System.out.println("2. Tierra");
            System.out.println("3. Fuego");
            System.out.println("4. Aire");
            System.out.println("5. Avatar");
            System.out.print("Seleccione una opcion: ");
            int tipo = sc.nextInt();
            sc.nextLine();

            switch(tipo){
                case 1: personajes.add(new MaestroAgua(nombre,nacion,genero,edad,vivo,energia)); break;
                case 2: personajes.add(new MaestroTierra(nombre,nacion,genero,edad,vivo,energia)); break;
                case 3: personajes.add(new MaestroFuego(nombre,nacion,genero,edad,vivo,energia)); break;
                case 4: personajes.add(new MaestroAire(nombre,nacion,genero,edad,vivo,energia)); break;
                case 5: personajes.add(new Avatar(nombre,nacion,genero,edad,vivo,energia)); break;
                default: System.out.println("Opcion invalida");
            }
        } else {
            personajes.add(new Sokka(nombre,nacion,genero,edad,vivo,energia));
        }
    }

    static void guardarDatos() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Personaje p : personajes) {
                String tipo = p.getClass().getSimpleName();
                bw.write(tipo + ";" + p.nombre + ";" + p.nacion + ";" + p.genero + ";" + p.edad + ";" + p.estaVivo + ";" + p.energia);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    static void cargarDatos() {
        personajes.clear();
        File f = new File(ARCHIVO);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {

                try {
                    String[] p = linea.split(";");

                    if (linea.length() <= 1) {
                        continue;
                    }
                    int energia = Integer.parseInt(p[6]);
                    if (energia < 0) throw new EnergiaNegativaException("Energia negativa");

                    String tipo = p[0];
                    String nombre = p[1];
                    String nacion = p[2];
                    String genero = p[3];
                    int edad = Integer.parseInt(p[4]);
                    boolean vivo = Boolean.parseBoolean(p[5]);

                    switch (tipo) {
                        case "MaestroAgua": personajes.add(new MaestroAgua(nombre, nacion, genero, edad, vivo, energia)); break;
                        case "MaestroTierra": personajes.add(new MaestroTierra(nombre, nacion, genero, edad, vivo, energia)); break;
                        case "MaestroFuego": personajes.add(new MaestroFuego(nombre, nacion, genero, edad, vivo, energia)); break;
                        case "MaestroAire": personajes.add(new MaestroAire(nombre, nacion, genero, edad, vivo, energia)); break;
                        case "Avatar": personajes.add(new Avatar(nombre, nacion, genero, edad, vivo, energia)); break;
                        case "Sokka": personajes.add(new Sokka(nombre, nacion, genero, edad, vivo, energia)); break;
                    }
                } catch (EnergiaNegativaException e) {
                    System.out.println("Linea omitida por energia negativa.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
    }
}