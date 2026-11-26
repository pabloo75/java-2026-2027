package iu;
import java.util.Scanner;
import core.Mesa;
import core.Jugador;
import core.Juego;

public class IU {
    private final Scanner kb;
    public IU() {
        kb = new Scanner(System.in);
    }

    public String pedirNombre(){
        System.out.println("Bienvenido a Hundir la flota!!!!!");
        System.out.println("Escribe tu nombre: ");
        String nombre = kb.nextLine().trim();
        if(nombre.isEmpty()){
            System.out.println("Nombre vacío, estableciendo nombre predeterminado");
            nombre = "Jugador1";

        }
        return nombre;
    }

    public void MostrarMesa(Mesa mesa){

    }





}




