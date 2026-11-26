import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Veiculo> veiculos = new ArrayList<>();
    private static List<Aluguel> alugueis = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void inicializarDados() {
        veiculos.add(new Carro("ABC-1D23", "Volkswagen Fox Prime 1.6", 2022, 140.00, 32500.0, StatusVeiculo.DISPONIVEL, 4));
        veiculos.add(new Moto("XYZ-9K88", "Honda CB 300F Twister", 2024, 95.00, 8400.0, StatusVeiculo.MANUTENCAO, 293));
        veiculos.add(new Van("JKL-4M56", "Mercedes-Benz Sprinter", 2023, 380.00, 51200.0, StatusVeiculo.DISPONIVEL, 15));

        alugueis.add(new AluguelBasico("Carlos", 3, StatusAluguel.ATIVO));
        alugueis.add(new AluguelExecutivo("Mariana",3, StatusAluguel.ATIVO, "Roberto Almeida"));
    }

    public static void main(String[] args) {
        inicializarDados();
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcao) {
                    case 1:
                        associarVeiculoAluguel();
                        break;
                    case 2:
                        exibirTodosVeiculos();
                        break;
                    case 3:
                        exibirTodosAlugueis();
                        break;
                    case 4:
                        exibirVeiculosDisponiveis();
                        break;
                    case 5:
                        avaliarObjetosAvaliaveis();
                        break;
                    case 6:
                        realizarInspecaoVeiculos();
                        break;
                    case 7:
                        removerVeiculosEmManutencao();
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite apenas números inteiros.");
                scanner.nextLine(); 
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Operação não permitida: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n================ LOCADORA DE AUTOMÓVEIS ================");
        System.out.println("1. Associar veículos a um aluguel");
        System.out.println("2. Exibir todos os veículos cadastrados");
        System.out.println("3. Exibir todos os aluguéis cadastrados");
        System.out.println("4. Exibir apenas veículos disponíveis");
        System.out.println("5. Avaliar objetos que implementam Avaliavel");
        System.out.println("6. Realizar inspeção em veículos que implementam Inspecionavel");
        System.out.println("7. Remover veículos em manutenção do sistema");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void associarVeiculoAluguel() {
        exibirTodosAlugueis();
        System.out.print("\nInforme o numero do contrato de aluguel: ");
        int idAluguel = scanner.nextInt();
        scanner.nextLine();

        Aluguel aluguelSelecionado = alugueis.get(idAluguel);

        exibirVeiculosDisponiveis();
        System.out.print("\nInforme a placa do veículo que deseja associar: ");
        String placa = scanner.nextLine().trim();

        Veiculo veiculoSelecionado = buscarVeiculoPorPlaca(placa);
        if (veiculoSelecionado == null) {
            System.out.println("Veículo não encontrado.");
            return;
        }

        aluguelSelecionado.addVeiculo(veiculoSelecionado);;
        System.out.println("Veículo " + veiculoSelecionado.getPlaca() + " associado com sucesso ao cliente: " + aluguelSelecionado.getNomeCliente() + "!");
    }

    private static void exibirTodosVeiculos() {
        System.out.println("\n--- TODOS OS VEÍCULOS CADASTRADOS ---");
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }
        for (Veiculo v : veiculos) {
            System.out.println(v);
        }
    }

    private static void exibirTodosAlugueis() {
        System.out.println("\n--- TODOS OS ALUGUÉIS CADASTRADOS ---");
        if (alugueis.isEmpty()) {
            System.out.println("Nenhum aluguel cadastrado.");
            return;
        }
        for (Aluguel a : alugueis) {
            System.out.println(a);
        }
    }

    private static void exibirVeiculosDisponiveis() {
        System.out.println("\n--- VEÍCULOS DISPONÍVEIS ---");
        boolean encontrou = false;
        for (Veiculo v : veiculos) {
            if (v.getStatus() == StatusVeiculo.DISPONIVEL) {
                System.out.println(v);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum veículo disponível no momento.");
        }
    }

    private static void avaliarObjetosAvaliaveis() {
        List<Avaliavel> avaliaveis = new ArrayList<>();

        for (Veiculo v : veiculos) {
            if (v instanceof Avaliavel) {
                avaliaveis.add((Avaliavel) v);
            }
        }
        for (Aluguel a : alugueis) {
            if (a instanceof Avaliavel) {
                avaliaveis.add((Avaliavel) a);
            }
        }

        if (avaliaveis.isEmpty()) {
            System.out.println("Não há objetos avaliáveis cadastrados.");
            return;
        }

        System.out.println("\n--- OBJETOS AVALIÁVEIS (CARROS, VANS E ALUGUÉIS EXECUTIVOS) ---");
        for (int i = 0; i < avaliaveis.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, avaliaveis.get(i));
        }

        System.out.print("Selecione o número do item para avaliar: ");
        int indice = scanner.nextInt() - 1;
        if (indice < 0 || indice >= avaliaveis.size()) {
            System.out.println("Seleção inválida.");
            return;
        }

        System.out.print("Digite a nota (1 a 5): ");
        int nota = scanner.nextInt();
        scanner.nextLine();

        avaliaveis.get(indice).avaliar(nota);
    }

    private static void realizarInspecaoVeiculos() {
        List<Inspecionavel> inspecionaveis = new ArrayList<>();

        for (Veiculo v : veiculos) {
            if (v instanceof Inspecionavel) {
                inspecionaveis.add((Inspecionavel) v);
            }
        }

        if (inspecionaveis.isEmpty()) {
            System.out.println("Nenhum veículo inspecionável cadastrado.");
            return;
        }

        System.out.println("\n--- VEÍCULOS INSPECIONÁVEIS (MOTOS E VANS) ---");
        for (int i = 0; i < inspecionaveis.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, inspecionaveis.get(i));
        }

        System.out.print("Selecione o número do veículo para inspecionar: ");
        int indice = scanner.nextInt() - 1;
        scanner.nextLine();

        if (indice < 0 || indice >= inspecionaveis.size()) {
            System.out.println("Seleção inválida.");
            return;
        }

        inspecionaveis.get(indice).realizarInspecao();
    }

    private static void removerVeiculosEmManutencao() {
        Iterator<Veiculo> it = veiculos.iterator();
        int removidos = 0;

        while (it.hasNext()) {
            Veiculo v = it.next();
            if (v.getStatus() == StatusVeiculo.MANUTENCAO) {
                System.out.println("Removendo veículo em manutenção: " + v.getPlaca() + " (" + v.getModelo() + ")");
                it.remove();
                removidos++;
            }
        }

        if (removidos == 0) {
            System.out.println("Nenhum veículo em manutenção encontrado para remoção.");
        } else {
            System.out.println("Total de veículos removidos: " + removidos);
        }
    }

    private static Veiculo buscarVeiculoPorPlaca(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }
}