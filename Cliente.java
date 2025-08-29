import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Cliente extends Pessoa {
    List<Contrato> alugueis = new ArrayList<>();

    public boolean alugar(Veiculo v) {
        Contrato novoContrato = new Contrato();
        novoContrato.veiculoAlugado = v;
        novoContrato.dataRetirada = new Date();
        this.alugueis.add(novoContrato);
        System.out.println("Veículo alugado com sucesso.");
        return true;
    }

    public void devolverVeiculo(Contrato contrato) {
        if(this.alugueis.contains(contrato)) {
            contrato.dataDevolucao = new Date();
            this.alugueis.remove(contrato);
            System.out.println("Veículo devolvido com sucesso.");
        } else {
            System.out.println("Contrato não encontrado para este cliente.");
        }
    }
}