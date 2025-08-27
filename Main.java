public class Main {
    public static void main(String[] args) {
        // Instanciar o objeto 'pessoa1' a partir da classe 'Pessoa'
        gerente F1 = new gerente("Ana", 3000.00, 1.2);

        // Instanciar outro objeto
        vendedor F2 = new vendedor("Bruno", 2.000, 1.1);

        // Acessar e chamar o método do objeto
        F1.CalcularPagamento(); 
        F2.CalcularPagamento();
    }
}