
public class Visualizador {

    //esta clase solo tiene un metodo, y lo que hace es
    //dibujar la carta en la pantalla
    public static void carta(Carta c, Posicion p){

        //primero dibuja el borde que es un cuadrado negro
        Square cuadradoBorde= new Square();
        cuadradoBorde.changeColor("black");
        cuadradoBorde.makeVisible();
        cuadradoBorde.cambiarTamano(100, 180);
        cuadradoBorde.setPosicion(p.posX, p.posY);

        //y encima se dibuja un cuadrado blanco
        // para la parte de enfrente de la carta
        Square cuadradoCarta= new Square();
        cuadradoCarta.changeColor("white");
        cuadradoCarta.makeVisible();
        cuadradoCarta.cambiarTamano(88, 170);
        cuadradoCarta.setPosicion(p.posX+6, p.posY+6);

        //creo dos variables para simbolo que es el tipo
        //y para el color que debe tener, se asignan con un switch
        String simbolo;
        String color;
        switch (c.getTipo()) {
            case CORAZON: simbolo = "♥"; color = "red"; break;
            case DIAMANTE: simbolo = "♦"; color = "red"; break;
            case TREBOL: simbolo = "♣"; color = "black"; break;
            case ESPADA: simbolo = "♠"; color = "black"; break;
            default: simbolo = "?"; color = "black";
        }

        //luego tengo que obtener el valor de la carta y 
        //se transforma a string, se cambia a letra para
        //los valores que se deben mostrar como letra
        int valor = c.getValor();
        String valorTexto;
        switch (valor) {
            case 1:  valorTexto = "A"; break;
            case 11: valorTexto = "J"; break;
            case 12: valorTexto = "Q"; break;
            case 13: valorTexto = "K"; break;
            default: valorTexto = String.valueOf(valor);
        }

        //crear y obtiene el objeto canvas que es en donde se dibujan
        //los elementos graficos
        //se usa para todas las cartas, para que los simbolos se dibujen
        //en la misma ventana
        Canvas canvas = Canvas.getCanvas();
        //el metodo drawstring lo agregue en canvas para poder escribir 
        //los simbolos y numeros, que van en la parte de arriba de la carta
        canvas.drawString(valorTexto+simbolo, p.posX + 10, p.posY + 20, color, 16);

        valor=8;

        //segun el valor que haya tocado, se dibuja el simbolo en todas
        //las posiciones correspondientes que ya son fijas
        switch (valor) {
            case 1:
                canvas.drawString(simbolo, p.posX + 40, p.posY + 100, color, 25);
                break;
            case 2:
                canvas.drawString(simbolo, p.posX + 40, p.posY + 70, color, 25);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 130, color, 25);
                break;
            case 3:
                canvas.drawString(simbolo, p.posX + 40, p.posY + 50, color, 25);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 150, color, 25);
                break;
            case 4:
                canvas.drawString(simbolo, p.posX + 15, p.posY + 70, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 70, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 130, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 130, color, 25);
                break;
            case 5:
                canvas.drawString(simbolo, p.posX + 15, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 55, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 35, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 140, color, 25);
                canvas.drawString(simbolo, p.posX + 55, p.posY + 140, color, 25);
                break;
            case 6:
                canvas.drawString(simbolo, p.posX + 15, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 55, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 55, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 140, color, 25);
                canvas.drawString(simbolo, p.posX + 55, p.posY + 140, color, 25);
                break;
            case 7: 
                canvas.drawString(simbolo, p.posX + 15, p.posY + 60, color, 20);
                canvas.drawString(simbolo, p.posX + 65, p.posY + 60, color, 20);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 100, color, 20);
                canvas.drawString(simbolo, p.posX + 65, p.posY + 100, color, 20);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 140, color, 20);
                canvas.drawString(simbolo, p.posX + 65, p.posY + 140, color, 20);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 100, color, 20);
                break;
            case 8:
                canvas.drawString(simbolo, p.posX + 15, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 140, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 140, color, 25);
                canvas.drawString(simbolo, p.posX + 38, p.posY + 80, color, 25);
                canvas.drawString(simbolo, p.posX + 38, p.posY + 120, color, 25);
                break;
            case 9:
                canvas.drawString(simbolo, p.posX + 15, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 38, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 38, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 100, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 140, color, 25);
                canvas.drawString(simbolo, p.posX + 38, p.posY + 140, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 140, color, 25);
                break;
            case 10:
                canvas.drawString(simbolo, p.posX + 15, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 90, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 120, color, 25);
                canvas.drawString(simbolo, p.posX + 15, p.posY + 150, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 60, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 90, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 120, color, 25);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 150, color, 25);
                canvas.drawString(simbolo, p.posX + 38, p.posY + 75, color, 25);
                canvas.drawString(simbolo, p.posX + 38, p.posY + 135, color, 25);
                break;
        case 11:
            canvas.drawString(simbolo, p.posX+30, p.posY+100, color, 40);
            break;

        case 12:
            canvas.drawString(simbolo, p.posX+30, p.posY+100, color, 40);
            break;

        case 13:
            canvas.drawString(simbolo, p.posX+30, p.posY+100, color, 40);
            break;
        }
    }
}
