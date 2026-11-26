public class AluguelPremium extends Aluguel {

    public AluguelPremium(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente,quantidadeDias,status);
    }


    @Override
    public String toString() {
        return "Aluguel Premium   -> " + super.toString()
                + " | Franquia: Km Ilimitada | Seguro: Incluso";
    }

    @Override 
    public void exibirDetalhes(){
        calcularValorTotal();
        String descricaoinicial = String.format("Cliente: %s - Dias: %d - Total Estimado: R$ %.2f - Veículos: %s", getNomeCliente(), getQuantidadeDias(),getValorTotal(), exibirVeiculos());
        System.out.println("Aluguel Premium - " + descricaoinicial + "- Status: " + getStatus() + "- Possui seguro" + "- Franquia Ilimitada");
    }

    @Override 
    public boolean possuiSeguroIncluso(){
        return true;
    };
}