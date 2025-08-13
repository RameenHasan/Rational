public class divide implements Operation{
    @Override
    public Rational calculate(Rational a, Rational b) {
        return new Rational(
                a.getNumerator() * b.getDenominator(),
                a.getDenominator() * b.getNumerator()
        );
    }
}