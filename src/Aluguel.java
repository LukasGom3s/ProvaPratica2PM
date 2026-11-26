/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author glbra
 */
public abstract class Aluguel {

    private String nomeCliente;
    private int quantidadeDias;
    private double valorTotal;
    private StatusAluguel status;
    private final List<Veiculo> veiculos;

    public Aluguel(String nomeCliente, int quantidadeDias,StatusAluguel status) {

        this.nomeCliente = nomeCliente;
        this.quantidadeDias = quantidadeDias;
        this.status = status;
        this.veiculos = new ArrayList<>();
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getQuantidadeDias() {
        return quantidadeDias;
    }

    public void setQuantidadeDias(int quantidadeDias) {
        this.quantidadeDias = quantidadeDias;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void calcularValorTotal() {
        double totalCalculado = 0;
        for(Veiculo v : veiculos){
            totalCalculado += v.getValorDiaria() * quantidadeDias;
        }
        this.valorTotal = totalCalculado;
    }

    public StatusAluguel getStatus() {
        return status;
    }

    public void setStatus(StatusAluguel status) {
        this.status = status;
    }

    public void addVeiculo(Veiculo veiculo){
        veiculos.add(veiculo);
    }

    public String exibirVeiculos(){
        if (veiculos.isEmpty()) {
            return "Nenhum veículo associado";
        }

        StringBuilder placas = new StringBuilder();
        for (int i = 0; i < veiculos.size(); i++) {
            placas.append(veiculos.get(i).getPlaca());
            if (i < veiculos.size() - 1) {
                placas.append(", ");
            }
        }
        return placas.toString();
    }

    public abstract void exibirDetalhes();

    public abstract boolean possuiSeguroIncluso();
    
}
