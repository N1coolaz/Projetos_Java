public class tabuada2 {
    public static void main(String[] args) {
        int tabuada = 1, x, valor;
        while (tabuada <= 10) {
            x = 0;
            System.out.println("TABUADA DO "+ tabuada);
            while (x <= 10) {
                valor = tabuada * x;
                System.out.println(tabuada + " X " + x + " = "+ valor);
                x++;
            }
        tabuada++;
        }
    }
}
