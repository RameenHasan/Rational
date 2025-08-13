public class subtract implements Operation{
    @Override
    public Rational calculate(Rational a, Rational b) {
        int n1 = a.getNumerator();
        int d1 = a.getDenominator();
        int n2 = b.getNumerator();
        int d2 = b.getDenominator();

        return new Rational(n1 * d2 - n2 * d1, d1 * d2);
    }

}