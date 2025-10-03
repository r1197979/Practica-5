
public class Main {
    
        public static void main(String[] args) {

            //en esta linea saltaba el error de "no se puede hacer una referencia estatica
            //a un metodo no estatico", el metodo original carta(Carta,Posicion) no era estatico.
            // el main si es estatico, entonces para poder utilizar  esa forma de invocar al visualizador
            //hice al metodo "carta" en Visualizador estatico tambien.
 
        //crear las cartas del mazo
        Mazo mazo = new Mazo();
        //invocar al metodo utilizando el objeto creado
        //para mezclar las cartas del mazo
        mazo.barajarMazo();
        //crear un objeto itpo carta para utilizar un meotdo que tome una
        Carta carta = mazo.tomarCarta();  
        //mandarla al visualizador para que sea dibujada  
        Visualizador.carta(carta, new Posicion(100, 40));
    }


}
