package calculadora;

// Classe para testar a funcionalidade da Calculadora.
// A classe Calculadora deve estar no mesmo pacote (ou ser importada).
public class TesteCalculadora {

    public static void main(String[] args) {
        
        // 1. Instancio a classe Calculadora para poder usar seus métodos.
        Calculadora calc = new Calculadora();
        
        System.out.println("--- Testes de Operações Válidas ---");
        
        // Teste 1: Soma (2 + 3), espero o resultado 5.
        System.out.println(calc.calcular(2, 3, "+")); 
        
        // Teste 2: Subtração (10 - 4), espero o resultado 6.
        System.out.println(calc.calcular(10, 4, "-"));
        
        // Teste 3: Multiplicação (3 * 5), espero o resultado 15.
        System.out.println(calc.calcular(3, 5, "*"));
        
        // Teste 4: Divisão (8 / 2), espero o resultado 4.
        System.out.println(calc.calcular(8, 2, "/")); 

        // --- Teste de Exceção: Divisão por Zero ---
        // Uso try-catch para garantir que a exceção de divisão por zero seja tratada corretamente.
        System.out.println("\n--- Teste de Exceção: Divisão por Zero ---");
        try {
            // Chamo a operação que deve lançar a exceção, já que o divisor é zero.
            System.out.println(calc.calcular(8, 0, "/")); 
        } catch (IllegalArgumentException e) {
            // Capturo a exceção esperada e imprimo sua mensagem de erro.
            System.out.println(e.getMessage());
        }

        // --- Teste de Exceção: Operador Inválido ---
        // Uso try-catch para capturar a exceção de operador que não existe.
        System.out.println("\n--- Teste de Exceção: Operador Inválido ---");
        try {
            // Chamo a operação com um operador inválido ("x") para provocar a exceção.
            System.out.println(calc.calcular(5, 5, "x")); 
        } catch (IllegalArgumentException e) {
            // Capturo a exceção esperada para operador inválido e mostro a mensagem.
            System.out.println(e.getMessage());
        }
        
        System.out.println("\n--- Testes Concluídos ---");
    }
}