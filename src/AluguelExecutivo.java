import java.util.ArrayList;
import java.util.List;

public class AluguelExecutivo extends Aluguel implements Avaliavel {
    private final String nomeMotorista;
    private final List<Integer> avaliacoes = new ArrayList<>();

    public AluguelExecutivo(String nomeCliente, int quantidadeDias, StatusAluguel status, String nomeMotorista) {
        super(nomeCliente,quantidadeDias,status);
        this.nomeMotorista = nomeMotorista;
    }

    public String getNomeMotorista() {
        return nomeMotorista;
    }

    @Override
    public void avaliar(int nota) {
        if (nota < 1 || nota > 5) {
            throw new IllegalArgumentException("A nota de avaliação deve estar entre 1 e 5.");
        }
        avaliacoes.add(nota);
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
        calcularValorTotal();
        String descricaoinicial = String.format("Cliente: %s - Dias: %d - Total Estimado: R$ %.2f - Veículos: %s", getNomeCliente(), getQuantidadeDias(),getValorTotal(), exibirVeiculos());
        System.out.println("Aluguel Executivo - " + descricaoinicial + "- Status: " + getStatus() + "- Não possui seguro" + " - Motorista: " + getNomeMotorista() + " - Avaliação: " + calcularMediaAvaliacoes());
    }


    @Override 
    public boolean possuiSeguroIncluso(){
        return false;
    };
}