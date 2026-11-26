public class AluguelBasico extends Aluguel {
    private static final int LIMITE_KM = 100;

    public AluguelBasico(String nomeCliente, int quantidadeDias, StatusAluguel status) {
        super(nomeCliente,quantidadeDias,status);
    }

    public int getLimiteKmPorDia() {
        return LIMITE_KM;
    }

    @Override 
    public void exibirDetalhes(){
        calcularValorTotal();
        String descricaoinicial = String.format("Cliente: %s - Dias: %d - Total Estimado: R$ %.2f - Veículos: %s", getNomeCliente(), getQuantidadeDias(),getValorTotal(), exibirVeiculos());
        System.out.println("Aluguel Básico - " + descricaoinicial + "- Status: " + getStatus() + "- Não possui seguro");
    }

    @Override 
    public boolean possuiSeguroIncluso(){
        return false;
    };
}