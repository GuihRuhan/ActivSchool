public class Carro extends Veiculo {
    int numPassageiros;

    @Override
    public int descolar() {
        System.out.println("O carro está decolando.");
        return 100;
    }
}