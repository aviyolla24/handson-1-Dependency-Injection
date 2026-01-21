package dengandi.calculator;

public class Main {
    public static void main(String[] args) {
        // Menggunakan Penjumlahan
        Calculator calc1 = new Calculator(new Addition());
        calc1.calculate(5, 3); // Output: Result: 8

        // Menggunakan Perkalian
        Calculator calc2 = new Calculator(new Multiplication());
        calc2.calculate(5, 3); // Output: Result: 15

        // Menggunakan Pengurangan
        Calculator calc3 = new Calculator(new Subtraction());
        calc3.calculate(5, 3); // Output: Result: 2
    }
}
