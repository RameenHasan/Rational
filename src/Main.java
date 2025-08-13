public class Main {
    public static void main(String[] args){
        Rational r1 = new Rational(5,6);
        Rational r2 = new Rational(10,6);

        Operation add = new add();
        Operation subtract = new subtract();
        Operation multiply = new multiply();
        Operation divide = new divide();
        Rational result = add.calculate(r1,r2);
        Rational result1 = subtract.calculate(r1,r2);
        Rational result2 = multiply.calculate(r1,r2);
        Rational result3 = divide.calculate(r1,r2);


        System.out.println("Addition: " + result);
        System.out.println("Subtraction: " +result1);
        System.out.println("Multiplication: " +result2);
        System.out.println("Division: " +result3);










    }
}