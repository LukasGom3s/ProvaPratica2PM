public class Moto extends Veiculo implements Inspecionavel {
    @SuppressWarnings("FieldMayBeFinal")
    private int cilindrada;
    private boolean inspecionada;

    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria,
                double quilometragem, StatusVeiculo status, int cilindrada) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
        this.inspecionada = false;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public void realizarInspecao() {
        this.inspecionada = true;
        if (getStatus() == StatusVeiculo.MANUTENCAO) {
            setStatus(StatusVeiculo.DISPONIVEL);
        }
        System.out.printf("Inspeção concluída na Moto %s (%s) - %dcc.%n", getModelo(), getPlaca(), cilindrada);
    }

    @Override
    public String toString() {
        return "Moto  -> " + super.toString() + String.format(" | Cilindrada: %dcc | Inspecionada: %s",
                cilindrada, inspecionada ? "Sim" : "Não");
    }

    @Override 
    public void exibirDetalhes(){
        String descricaoinicial = String.format("%s %s %d - Diária: R$ %.2f - Km: %.1f - Status: %s",getPlaca(), getModelo(), getAnoFabricacao(), getValorDiaria(), getQuilometragem(), getStatus());
        if(inspecionada){
            System.out.println("Moto - " + descricaoinicial + " Cilindrada: " + cilindrada + "Inspecionada: sim.");
        }else{
            System.out.println("Moto - " + descricaoinicial + " Cilindrada: " + cilindrada + "Inspecionada: não.");
        }
    }


    @Override
    public boolean possuiSeguroEspecial(){
        return true;
    }
}