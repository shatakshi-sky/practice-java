class Calculator {

    // Addition of two integers
    int add(int a, int b) {
        return a + b;
    }

    // Addition of three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Addition of two decimal numbers
    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Addition of two integers: " + calc.add(10, 20));

        System.out.println("Addition of three integers: " + calc.add(10, 20, 30));

        System.out.println("Addition of two decimal numbers: " + calc.add(10.5, 20.5));
    }
}
