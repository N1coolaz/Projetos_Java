public class Contador2 {
    public static void main(String[] args) {
        int contador = 0;
        int acumulador = 0;
        while (contador <= 1000) {
            contador ++;
            acumulador += contador;
            System.out.println(contador);
            System.out.println(acumulador);
            System.out.println(" ");
        }
    }
}
