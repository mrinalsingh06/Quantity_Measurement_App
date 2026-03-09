package bridgelabz_wipro_UC14;

public enum ArithmeticOperation {

    ADD {
        public double compute(double a, double b) {
            return a + b;
        }
    },
    SUBTRACT {
        public double compute(double a, double b) {
            return a - b;
        }
    },
    DIVIDE {
        public double compute(double a, double b) {
            if (b == 0)
                throw new ArithmeticException("Division by zero");
            return a / b;
        }
    };
    public abstract double compute(double a, double b);

}
