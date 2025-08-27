public class Main {
    public static void main(String[] args) {

        Veiculo veiculo1 = new Carro("Toyota", "Corolla", 4);
        Veiculo veiculo2 = new Caminhao("Volvo", "FH", 18.5);

        veiculo1.descricao(); 
        veiculo2.descricao(); 

        System.out.println(veiculo1); 
        System.out.println(veiculo2); 
    }
}
