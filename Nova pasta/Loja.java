import java.util.Scanner;
public class Loja {
    public static void main(String[] args) {

        double larguraArea, comprimentoArea, valorUnitario;
        final double caixaCobertura = 2.5;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe a largura da área a ser revestida: ");
        larguraArea = teclado.nextFloat();
        System.out.println("Informe o comprimento da área a ser revestida: ");
        comprimentoArea = teclado.nextFloat();
        System.out.println("Valor unitário da caixa R$");
        valorUnitario = teclado.nextFloat();

        double areaTotal = larguraArea*comprimentoArea;
        double totalCaixas = areaTotal/caixaCobertura;
        totalCaixas = (double) Math.ceil(totalCaixas);
        double valorTotal = totalCaixas*valorUnitario;

        System.out.println("O total de caixas serão de "+totalCaixas+" caixas");
        System.out.printf("O total será de: R$%.2f", valorTotal);

    }
}
