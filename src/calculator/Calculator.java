package calculator;

import operations.pow.Pow;
import operations.hex.Hex;
import operations.binary.Binary;
import operations.addition.Addition;
import operations.multiply.Multiply;
import operations.dividing.Dividing;
import operations.tetration.Tetration;
import operations.subtraction.Subtraction;

public class Calculator {
    public double add(double a , double b){
        return Addition.addition(a,b);
    }
    public double sub(double a , double b) { return Subtraction.subtract(a,b); }
    public double mult(double a , double b) { return Multiply.multiply(a,b); }
    public double div(double a , double b) throws Exception { return Dividing.dividing(a,b); }
    public double pow(double a , int b) { return Pow.pow(a,b); }
    public String bin(double a) { return Binary.toBinary(a); }
    public String hex(double a) { return Hex.toHex(a);}
    public Double tetrate(double a , int b) { return Tetration.tetration(a,b); }
}
