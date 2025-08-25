class Funcionarios{
    private String nome;
    private double salarioBase;
    
    public Funcionarios(String nome, double salarioBase){
this.nome = nome;
this.salarioBase = salarioBase;
}
public double calcularPagamento(){
    return salarioBase;
}
public String getNome(){
    return nome;
}
public double getsalarioBase(){
    return salarioBase;
}
}
