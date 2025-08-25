import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args) {
        List<Funcionarios> funcionarios = new ArrayList<>();

        funcionarios.add(new gerente("João", 5000.00));
        funcionarios.add(new vendedor("Maria", 2500.00));
        funcionarios.add(new vendedor("Carlos", 2800.00));
        funcionarios.add(new Funcionarios("Chris", 2350.00));
        funcionarios.add(new Funcionarios("Samuel", 2300.00));

        System.out.println("Relatorio do pagamento");
        System.out.println("-----------------------");

    for (Funcionarios f : funcionarios) {
        System.out.printf("nome: %$, Pagamento Total: R$ %.2f\n", f.getNome(), f.calcularPagamento());
    }

    }
}