public class Rational {
    private int numerator;
    private int denominator;

    public Rational(int numerator, int denominator) {
        if (denominator == 0) {
            System.out.println("enter denominator greater than zero");
        }
        this.numerator = numerator;
        this.denominator = denominator;
        simplify();

    }

    public int getNumerator() {return numerator;}

    public int getDenominator() {return denominator;}

    private int gcd(int a, int b) {
        // Keep looping until b becomes 0
        while (b != 0) {
            int temp = b;       // store b temporarily
            b = a % b;          // b becomes the remainder
            a = temp;           // a becomes the old b
        }
        return a; // when b == 0, a is the GCD
    }

    private void simplify() {
        int g = gcd(Math.abs(numerator), Math.abs(denominator));
        numerator /= g;
        denominator /= g;

        // Keep denominator positive
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
    }
    public String toString(){
        return numerator+ "/" +denominator;
    }
}


