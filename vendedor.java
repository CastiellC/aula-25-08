public class vendedor extends Funcionarios{
    private static double ComissaoFixa = 500.00;
    
    public vendedor(String nome, double salarioBase) {
    super(nome, salarioBase);
    }
    @Override
    public double calcularPagamento() {
        return getsalarioBase() + ComissaoFixa;
    }
}