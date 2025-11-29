package calculadora;

public class Calculadora { 

    // Variável para armazenar o resultado da última operação. Inicializada com 0.
    public int r = 0;

    public int calc(int a, int b, String op) {

        // Bloco principal de controle para a Calculadora
        if (op.equals( "+")) {
            // Se for adição
            r = a + b;
        } else if (op.equals( "-")) {
            // Se for subtração
            r = a - b;
        } else if (op.equals( "*")) {
            // Se for multiplicação
            r = a * b;
        } else if (op.equals("/")) {
            // Se for divisão, precisamos checar se o divisor é diferente de zero
            if (b != 0) {
                // Divisão normal, armazena o resultado (divisão de inteiros)
                r = a / b;
            } else {
                // Tratamento de erro: divisão por zero
                System.out.println("Erro: divisao por zero, operacao irregular"); 
                r = 0; // O resultado deve ser 0 em caso de erro
            }
        } else {
            // Tratamento de erro: operação não reconhecida
            System.out.println("Operacao invalida"); 
            r = 0; // O resultado deve ser 0 para operações inválidas
        }

        // Imprime o resultado da operação no console
        System.out.println("Resultado = " + r);
        
        // Retorna o resultado final
        return r;
    }
}