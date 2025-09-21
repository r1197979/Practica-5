
public class Carta {
    private int valor;
    private figura tipo;

public enum figura{
    CORAZON, DIAMANTE, ESPADA, TREBOL
}

    public Carta(int valor, figura tipo){
        this.valor= valor;
        this.tipo= tipo;
    }

    public String toString(){
        String valorFinal;

        if(valor==1){
            valorFinal= "A";
        }else if(valor==11){
            valorFinal= "J";
        }else if(valor==12){
            valorFinal= "Q";
        }else if(valor==13){
            valorFinal= "K";
        }else{
            valorFinal= ""+valor;
        }
        return valorFinal+" de "+tipo;
    }

    public int getValor(){
        return this.valor;
    }
    public figura getTipo(){
        return this.tipo;
    }
}
