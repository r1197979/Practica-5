 
public class Visualizador {

    public static void carta(Carta c, Posicion p){

        //dibujar el borde
        Square cuadradoBorde= new Square();
        cuadradoBorde.changeColor("black");
        cuadradoBorde.makeVisible();
        cuadradoBorde.cambiarTamano(100, 180);
        cuadradoBorde.setPosicion(p.posX, p.posY);

        //dibujar la carta
        Square cuadradoCarta= new Square();
        cuadradoCarta.changeColor("white");
        cuadradoCarta.makeVisible();
        cuadradoCarta.cambiarTamano(88, 170);
        cuadradoCarta.setPosicion(p.posX+6, p.posY+6);

        String simbolo;
        String color;
        switch (c.getTipo()) {
            case CORAZON: simbolo = "♥"; color = "red"; break;
            case DIAMANTE: simbolo = "♦"; color = "red"; break;
            case TREBOL: simbolo = "♣"; color = "black"; break;
            case ESPADA: simbolo = "♠"; color = "black"; break;
            default: simbolo = "?"; color = "black";
        }

        //obtener el valor de la carta
        int valor = c.getValor();
        String valorTexto;
        switch (valor) {
            case 1:  valorTexto = "A"; break;
            case 11: valorTexto = "J"; break;
            case 12: valorTexto = "Q"; break;
            case 13: valorTexto = "K"; break;
            default: valorTexto = String.valueOf(valor);
        }

        Canvas canvas = Canvas.getCanvas();
        
        canvas.drawString(valor+simbolo, p.posX + 10, p.posY + 20, color, 16);

        switch (valor) {
            case 1:
                canvas.drawString(simbolo, p.posX + 40, p.posY + 100, color, 24);
                break;
            case 2:
                canvas.drawString(simbolo, p.posX + 40, p.posY + 60, color, 24);
                canvas.drawString(simbolo, p.posX + 45, p.posY + 140, color, 24);
                break;
            case 3:
                canvas.drawString(simbolo, p.posX + 40, p.posY + 50, color, 24);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 100, color, 24);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 150, color, 24);
                break;
            case 4:
                canvas.drawString(simbolo, p.posX + 20, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 50, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 140, color, 30);
                canvas.drawString(simbolo, p.posX + 50, p.posY + 140, color, 30);
                break;
            case 5:
                canvas.drawString(simbolo, p.posX + 20, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 50, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 35, p.posY + 100, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 140, color, 30);
                canvas.drawString(simbolo, p.posX + 50, p.posY + 140, color, 30);
                break;
            case 6:
                canvas.drawString(simbolo, p.posX + 20, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 50, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 100, color, 30);
                canvas.drawString(simbolo, p.posX + 50, p.posY + 100, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 140, color, 30);
                canvas.drawString(simbolo, p.posX + 50, p.posY + 140, color, 30);
                break;
            case 7:
                canvas.drawString(simbolo, p.posX + 20, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 100, color, 30);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 100, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 140, color, 30);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 140, color, 30);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 40, color, 30);
                break;
            case 8:
                canvas.drawString(simbolo, p.posX + 20, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 60, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 100, color, 30);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 100, color, 30);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 140, color, 30);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 140, color, 30);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 40, color, 30);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 160, color, 30);
                break;
            case 9:
                canvas.drawString(simbolo, p.posX + 20, p.posY + 50, color, 24);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 50, color, 24);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 50, color, 24);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 100, color, 24);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 100, color, 24);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 100, color, 24);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 150, color, 24);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 150, color, 24);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 150, color, 24);
                break;
            case 10:
                canvas.drawString(simbolo, p.posX + 20, p.posY + 50, color, 24);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 50, color, 24);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 80, color, 24);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 80, color, 24);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 120, color, 24);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 120, color, 24);
                canvas.drawString(simbolo, p.posX + 20, p.posY + 150, color, 24);
                canvas.drawString(simbolo, p.posX + 60, p.posY + 150, color, 24);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 100, color, 24);
                canvas.drawString(simbolo, p.posX + 40, p.posY + 130, color, 24);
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
