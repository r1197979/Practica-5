
public class Main {
    
        public static void main(String[] args) {

        Mazo mazo = new Mazo();

        mazo.barajarMazo();

        Carta carta = mazo.tomarCarta();  
 
        Visualizador.carta(carta, new Posicion(100, 40));
    }


}
