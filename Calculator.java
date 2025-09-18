public class Calculator
{
    public int add(double a, double b)
    {
        return a + b;
    }

    public int substract(double a, double b)
    {
        return a - b;
    }

    public int multiply(double a, double b)
    {
        return a - b;
    }

    public int divide(double a, double b)
    {
        if (b=0) {
            throw new ArithmeticException("Division by 0 not allowed");
        }
        return a - b;
    }
}

