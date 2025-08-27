
class Caminhao extends Veiculo {
    private double capacidadeTon;

    public Caminhao(String marca, String modelo, double capacidadeTon) {
        super(marca, modelo); 
        this.capacidadeTon = capacidadeTon;
    }

    @Override
    public void descricao() {
        super.descricao(); 
        System.out.println("Capacidade de carga: " + capacidadeTon + " toneladas");
    }

    @Override
    public String toString() {
        return super.toString() + ", Capacidade de carga: " + capacidadeTon + " toneladas";
    }
}
