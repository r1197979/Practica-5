import java.util.ArrayList;

public class Juego {
    
    public static void main(String[] args){

        //crear el mazo
        Mazo mazo= new Mazo();
        System.out.println(mazo);
        System.out.println();
        System.out.println();

        //barajar el mazo
        mazo.barajarMazo();
        System.out.println("Mazo barajado: ");
        System.out.println(mazo);
        System.out.println();
        System.out.println();

        //jugadores
        Jugador jugador1= new Jugador("Roberta");
        Jugador jugador2= new Jugador("Ivanna");
        Jugador jugador3= new Jugador("Marianela");

        //repartiendo cartas accediendo al mazo de cada jugador
        ArrayList<Carta> cartasJ1= mazo.repartirCartas(5);
        jugador1.asignarCartas(cartasJ1);
        ArrayList<Carta> cartasJ2= mazo.repartirCartas(5);
        jugador2.asignarCartas(cartasJ2);
        ArrayList<Carta> cartasJ3= mazo.repartirCartas(5);

        //imprimir jugadores con sus cartas
        System.out.println(jugador1);
        System.out.println();
        System.out.println(jugador2);
        System.out.println();
        System.out.println(jugador3);
        System.out.println();

        //volver a mostrar el mazo ya que se le quitaron cartas
        //total quedan 37
        System.out.println(mazo);
        System.out.println();
        System.out.println();
        //el segundo jugador devuelve sus cartas
        mazo.agregarCarta(cartasJ2);

        //volver a mostrar el mazo
        // ahora se muestran 42 cartas
        System.out.println(mazo);
        System.out.println();
        System.out.println();

         //restablecer y mostrar mazo
        mazo.restablecerMazo();
        System.out.println(mazo);


    }
}

