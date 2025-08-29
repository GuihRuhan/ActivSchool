public class Caminhao extends Veiculo {
    int capacidade;

    @Override
    public int descolar() {
        System.out.println("O Caminhão desta se descolanco");
        return 1000;
    }

    int transportar() {
        System.out.println("O caminhão está se transportando com capacidade máxima");
        return this.capacidade;
    }

    public int transportar(int capacidadeTransportada) {
        System.out.println("Transportando " + capacidadeTransportada + " KG");
        return capacidadeTransportada;
    }
}