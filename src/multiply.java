public class multiply implements Operation{
    @Override
    public Rational calculate(Rational a, Rational b) {
        return new Rational(a.getNumerator() * b.getNumerator(),
                a.getDenominator() * b.getDenominator()
        );
    }
}
