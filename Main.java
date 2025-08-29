public class Main {
    public static void main(String[] args) {
        Carro c = new Carro();
        c.numPassageiros = 5;
        c.nome = "Sedan";
        c.dataProducao = new java.util.Date();
        c.potencia = 150.0;

        Carro c2 = new Carro();
        c2.numPassageiros = 2;
        c2.nome = "Hatch";
        c2.dataProducao = new java.util.Date();
        c2.potencia = 100.0;

        System.out.println("Carro 1: " + c.nome + ", Passageiros: " + c.numPassageiros + ", Potência: " + c.potencia);
        System.out.println("Carro 2: " + c2.nome + ", Passageiros: " + c2.numPassageiros + ", Potência: " + c2.potencia);

        // Testando o método descolar
        c.descolar();
        c2.descolar();
    }
}
