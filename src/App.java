public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Por favor, vaya introduciendo números enteros");
        System.out.println("Puede terminar mediante la introducción de un número negativo");
        int num = 0;
        int sumaImpar = 0;
        int contador = 0;
        int contadorImpar=0;
        int max = 0;
        while (num >= 0) {
            num = Integer.parseInt(System.console().readLine());
            if (num > 0) {
                if (num % 2 != 0){
                    sumaImpar += num;
                    contadorImpar++;
                }
                else{
                    if (num > max)
                        max = num;
                }
                contador++;
            }
        }
        System.out.printf("""
                Ha introducido %d números positivos
                La media de los impares es %.2f
                El máximo de los pares es %d""", contador, (double) sumaImpar/contadorImpar,max);
    }

}