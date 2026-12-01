package entities;

import exceptions.DivisaoPorZeroException;

public class Calculadora {

    public static double soma(double a , double b ){
        return a+b;
    }

    public static double subtracao(double a,double b ){
        return a-b;
    }

    public static double multiplicar(double a , double b ){
        return a*b;
    }

    public static double divisao( double a , double b )throws DivisaoPorZeroException {
        if (b==0){
            throw new DivisaoPorZeroException();
        }
        return a/b;
    }
}
