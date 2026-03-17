package classlearn;

public class Calculation {

    void sum(int a, int b){
        int sum = a + b;
        System.out.println("Sum of two numbers: " + sum);
    }

    void mult(int a, int b){
        int mult = a * b;
        System.out.println("Multiplication of two numbers: " + mult);
    }

    public static void main(String[] args){
        Calculation obj = new Calculation();
        obj.sum(5, 10);
        obj.mult(5, 10);
    }
}
