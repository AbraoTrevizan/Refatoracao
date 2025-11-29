package calculadora; 

public class TesteCalculadora {

    public static void main(String[] args) { 

        // Criei a minha Calculadora!
        Calculadora calc = new Calculadora(); 

        System.out.println("--- Executando Meus Testes da Calculadora ---"); 
        
        // Teste 1: Soma (2 + 3) -> Quero que dê 5!
        calc.calc(2, 3, "+"); 
        
        // Teste 2: Subtração (10 - 4) -> Quero que dê 6!
        calc.calc(10, 4, "-"); 
        
        // Teste 3: Multiplicação (3 * 5) -> Quero que dê 15!
        calc.calc(3, 5, "*"); 
        
        // Teste 4: Divisão (8 / 2) -> Quero que dê 4!
        calc.calc(8, 2, "/"); 
        
        // ** Testes de ERRO (Edge Cases e Inválidos) **

        // Teste 5: Divisão por Zero! Preciso ver se a minha Calculadora lida com isso.
        // Se ela não reclamar, algo está errado!
        calc.calc(8, 0, "/"); 
        
        // Teste 6: Operação Inválida. O que acontece se eu mandar um "x"?
        calc.calc(5, 5, "x"); 
        
        System.out.println("--- Testes Concluídos! Hora de verificar a saída! ---"); 
    }
}