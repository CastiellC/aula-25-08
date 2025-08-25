public class gerente extends Funcionarios {
    public gerente(String nome, double salarioBase){
        super(nome, salarioBase);
    }
    @Override
    public double calcularPagamento(){
        return getsalarioBase() * 1.20;
    }
}
