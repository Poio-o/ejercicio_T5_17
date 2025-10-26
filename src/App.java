public class App {
    public static void main(String[] args) throws Exception {
        try {
            int num;
            boolean pase = false;
            System.out.print("Introduzca un número entero positivo: ");
            do {
                num = Integer.parseInt(System.console().readLine());
                if (num < 0) {
                    System.out.println("""
                            El número introducido no es correcto.
                            Debe introducir un número positivo.
                                """);
                } else {
                    pase = true;
                }
            } while (pase == false);
            int resultado = 0;
            for (int i = num; i < num + 100; i++) {
                resultado += i;
            }
            System.out.printf("La suma de los 100 números siguientes a %d es %d", num, resultado);
        } catch (NumberFormatException e) {
            System.out.println("Número inválido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
