package calculadora;

public class Calculadora {

    // Meus métodos para as operações matemáticas básicas
    public int somar(int a, int b) {
        // Simplesmente retorna a soma de 'a' e 'b'
        return a + b;
    }

    public int subtrair(int a, int b) {
        // Retorna a diferença entre 'a' e 'b'
        return a - b;
    }

    public int multiplicar(int a, int b) {
        // Retorna o produto de 'a' e 'b'
        return a * b;
    }

    public int dividir(int a, int b) {
        // Preciso garantir que não estou dividindo por zero
        if (b == 0) {
            // Se tentar dividir por zero, lanço uma exceção
            throw new IllegalArgumentException("Divisão por zero não é permitida");
        }
        // Retorna o resultado da divisão inteira de 'a' por 'b'
        return a / b;
    }

    // Método principal para calcular com base no operador
    public int calcular(int a, int b, String operador) {
        // Uso um 'switch expression' para decidir qual operação chamar
        return switch (operador) {
            case "+" -> somar(a, b); // Chama o método de soma
            case "-" -> subtrair(a, b); // Chama o método de subtração
            case "*" -> multiplicar(a, b); // Chama o método de multiplicação
            case "/" -> dividir(a, b); // Chama o método de divisão
            default -> throw new IllegalArgumentException("Operador inválido: " + operador); // Se o operador não for reconhecido, lanço uma exceção
        };
    }
}