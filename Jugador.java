import java.util.ArrayList;

public class Jugador {

    public String nombre;
    private ArrayList<Carta> cartasJugador;

    public Jugador(String nombre){
        this.nombre= nombre;
        this.cartasJugador= new ArrayList<>();
    }

    public String toString(){

        String cadena= "Jugador "+nombre+" tiene las cartas: \n";

        if(cartasJugador.isEmpty()){
            cadena+= "Sin cartas";
        }else{

            for(Carta cartaActual: cartasJugador){
                cadena+= cartaActual.toString()+", ";
            }
        }
        return cadena;
    }

    public void asignarCartas(ArrayList<Carta> asignadas){
        cartasJugador.addAll(asignadas);
    }

    public void tirarCarta(Carta cartaTirada){
        cartasJugador.remove(cartaTirada);
    }
}
