package exceptions;

public class DivisaoPorZeroException extends Exception{

    public DivisaoPorZeroException(){
        super("Erro: não é possível dividir por zero.");
    }


}
