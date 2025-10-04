public class tabuada3 {
    public static void main(String[] args) {
        for(int tabuada = 10; tabuada <= 1; tabuada--){
            System.out.println("Tabuada do "+ tabuada);
                for(int x = 0; x <= 10; x++){
                    int valor = tabuada * x;
                    System.out.println(tabuada + " X " + x + " = "+ valor);
                }
        }
    }
}