public class AluguelBasico extends Aluguel {
    private static final int LimiteKM = 100;

    public AluguelBasico(String nomeCliente, int quantidadeDias, StatusAluguel status) {
        super(nomeCliente,quantidadeDias,status);
    }

    public int getLimiteKmPorDia() {
        return LimiteKM;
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