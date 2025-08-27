
class Veiculo {
    private String marca;
    private String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void descricao() {
        System.out.println("Veículo: " + marca + " " + modelo);
    }

    @Override
    public String toString() {
        return "Veículo: " + marca + " " + modelo;
    }
}
