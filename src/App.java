public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        int numero = 0;
        while (!correcto) {
            try {
                numero = Integer
                        .parseInt(System.console().readLine("Por favor, introduzca un número entero positivo: "));
                if (numero > 0) {
                    correcto = true;
                } else {
                    correcto = false;
                    System.out.println("Introduzca un número positivo por favor.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        int contador = 0;
        int n = 1;
        while (contador != numero) {
            int factorial = 1;
            int n1 = 1;
            for (int i = 0; i < n; i++){
                n1 *= factorial;
                factorial++;
            }
            System.out.println(n + "! = " + n1);
            n++;
            contador++;

        }
    }
}
