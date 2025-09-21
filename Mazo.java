import java.util.ArrayList;
import java.util.Collections;

public class Mazo {

    private ArrayList<Carta> cartas;

    public Mazo(){
        cartas = new ArrayList<>();
        crearMazo();
    }

    public void crearMazo(){

        for(int i=1; i<=13; i++){
            Carta nuevacarta= new Carta(i, Carta.figura.CORAZON);
            cartas.add(nuevacarta);
        }
        for(int i=1; i<=13; i++){
            Carta nuevacarta= new Carta(i, Carta.figura.DIAMANTE);
            cartas.add(nuevacarta);
        }
        for(int i=1; i<=13; i++){
            Carta nuevacarta= new Carta(i, Carta.figura.ESPADA);
            cartas.add(nuevacarta);
        }
        for(int i=1; i<=13; i++){
            Carta nuevacarta= new Carta(i, Carta.figura.TREBOL);
            cartas.add(nuevacarta);
        }

    }

    public void restablecerMazo(){
        cartas.clear();
        crearMazo();
    }

    public void barajarMazo(){
        Collections.shuffle(cartas);
    }

    public ArrayList<Carta> repartirCartas(int numeroDeCartas){
        barajarMazo();

        ArrayList<Carta> repartidas= new ArrayList<>();

        for(int i=0; i<numeroDeCartas; i++){
            if(cartas.isEmpty()){
                System.out.println("No quedan cartas");
            }else{

                repartidas.add(cartas.remove(0));
            }
        }
        return repartidas;
    }

    public Carta tomarCarta(){

        if(cartas.isEmpty()){
            System.out.println("No hay cartas para tomar");
            return null;
        }else{
            return cartas.remove(0);
        }
    }

    public void agregarCarta(ArrayList<Carta> agregadas){
        cartas.addAll(agregadas);
    }

    public String toString(){

        if(cartas.isEmpty()){
            return "Sin cartas";
        }else{
            String cadena= "Cartas en el mazo: \n";

            for(Carta cartaActual: cartas){
                cadena+= cartaActual.toString()+", ";
            }
            return cadena;
        }

    }
}
