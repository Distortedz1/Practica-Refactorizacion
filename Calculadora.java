public class Calculadora {
    public void p(int a, int b) {
        int r = a + b;
        System.out.println("Resultado: " + r);

        if (r > 10) {
            System.out.println("El resultado es mayor que 10");
        } else {
            System.out.println("El resultado es menor o igual a 10");
        }

        switch (r) {
            case 0:
                System.out.println("El resultado es cero");
                break;
            case 1:
                System.out.println("El resultado es uno");
                break;
            default:
                System.out.println("El resultado es otro número");
        }
    }
}
