import java.util.ArrayList;
import java.util.List;

public class Van extends Veiculo implements Avaliavel, Inspecionavel {
    private int capacidade;
    private List<Integer> avaliacoes = new ArrayList<>();
    private boolean inspecionada;

    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria,
               double quilometragem, StatusVeiculo status, int capacidade) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.capacidade = capacidade;
        this.inspecionada = false;
    }

    public int getcapacidade() {
        return capacidade;
    }

    @Override
    public void avaliar(int nota) {
        if (nota < 1 || nota > 5) {
            throw new IllegalArgumentException("A nota de avaliação deve estar entre 1 e 5.");
        }
        avaliacoes.add(nota);
        System.out.printf("Van %s (%s) avaliada com nota %d!%n", getModelo(), getPlaca(), nota);
    }

    @Override
    public void realizarInspecao() {
        this.inspecionada = true;
        if (getStatus() == StatusVeiculo.MANUTENCAO) {
            setStatus(StatusVeiculo.DISPONIVEL);
        }
        System.out.printf("Inspeção técnica concluída na Van %s (%s).%n", getModelo(), getPlaca());
    }

    public double calcularMediaAvaliacoes() {
        double media = 0;
        for(Integer valor : avaliacoes){
            media+=valor;
        }
        media = media/avaliacoes.size();
        return media;
    }

    @Override 
    public void exibirDetalhes(){
         String descricaoinicial = String.format("%s %s %d - Diária: R$ %.2f - Km: %.1f - Status: %s",getPlaca(), getModelo(), getAnoFabricacao(), getValorDiaria(), getQuilometragem(), getStatus());
         String inspecao = "";
         if(inspecionada){
            inspecao = "sim";
         }else{
            inspecao = "nao";
         }
        if(avaliacoes.isEmpty()){
            System.out.println("Van - " + descricaoinicial + "\n Capacidade: " + capacidade + " - " + "Avaliação: Sem avaliações" + "Inspecionada: " + inspecao);
        }
        else{
            System.out.println("Van - " + super.toString() + "\n Capacidade: " + capacidade + " - " + "Avaliação: " + calcularMediaAvaliacoes() + "Inspecionada: " + inspecao);
        }
    }

    @Override 
    public boolean possuiSeguroEspecial(){
        return true;
    }
}