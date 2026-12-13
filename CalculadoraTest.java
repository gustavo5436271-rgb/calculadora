public class CalculadoraTest {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        if (calc.sumar(2, 3) != 5) {
            throw new AssertionError("Fallo en suma");
        }
        if (calc.dividir(10, 2) != 5.0) {
            throw new AssertionError("Fallo en división");
        }
        System.out.println("Pruebas unitarias correctas.");
    }
}