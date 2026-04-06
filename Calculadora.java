public class Calculadora {
    public void p(int a, int b) {
        int r = a + b;
        System.out.println("Resultado: " + r);

        if (r > 10) {
            System.out.println("El resultado es mayor que 10");
        } else {
            System.out.println("El resultado es menor o igual a 10");
        }
    }
}
