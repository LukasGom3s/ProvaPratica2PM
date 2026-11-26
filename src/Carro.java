import java.util.ArrayList;
import java.util.List;

public class Carro extends Veiculo implements Avaliavel {
    @SuppressWarnings("FieldMayBeFinal")
    private int quantidadePortas;
    @SuppressWarnings("FieldMayBeFinal")
    private List<Integer> avaliacoes = new ArrayList<>();

    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria,
                 double quilometragem, StatusVeiculo status, int quantidadePortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    @Override
    public void avaliar(int nota) {
        if (nota < 1 || nota > 5) {
            throw new IllegalArgumentException("A nota de avaliação deve estar entre 1 e 5.");
        }
        avaliacoes.add(nota);
        System.out.printf("Carro %s (%s) avaliado com nota %d!%n", getModelo(), getPlaca(), nota);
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
        if(avaliacoes.isEmpty()){
            System.out.println("Carro - " + descricaoinicial + "\n Portas: " + quantidadePortas + " - " + "Avaliação: Sem avaliações");
        }
        else{
            System.out.println("Carro - " + super.toString() + "\n Portas: " + quantidadePortas + " - " + "Avaliação: " + calcularMediaAvaliacoes());
        }
    }

    @Override 
    public boolean possuiSeguroEspecial(){
        return true;
    }
}