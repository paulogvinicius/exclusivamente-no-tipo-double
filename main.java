public class CalculadoraIMC {
    public static void main(String[] args) {
        // 1. Declaração de variáveis do tipo double
        double pesoAtual = 84.5;
        double altura = 1.75;
        double imcAlvo = 22.0;

        // 2. Processamento e Cálculos
        double imcAtual = pesoAtual / (altura * altura);
        double pesoIdeal = imcAlvo * (altura * altura);
        double diferencaPeso = pesoAtual - pesoIdeal;

        // 3. Exibição dos Resultados
        System.out.println("=== CÁLCULO DE IMC ===");
        System.out.println("Peso Atual: " + pesoAtual + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("IMC Atual: " + imcAtual);
        System.out.println("----------------------");
        System.out.println("Peso Ideal (para IMC 22.0): " + pesoIdeal + " kg");
        System.out.println("Precisa perder: " + diferencaPeso + " kg");
        
        // Exemplo de exibição formatada (2 casas decimais)
        System.out.printf("IMC Formatado: %.2f%n", imcAtual);
    }
}
