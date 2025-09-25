import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Tarefa> tarefas = new ArrayList<>();
    private static int proximoId = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao TODO List!");

        while (true) {
            exibirMenu();
            int opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    adicionarTarefa();
                    break;
                case 2:
                    listarTarefas();
                    break;
                case 3:
                    marcarTarefaConcluida();
                    break;
                case 4:
                    desmarcarTarefa();
                    break;
                case 5:
                    removerTarefa();
                    break;
                case 6:
                    System.out.println("Obrigado por usar o TODO List! Até logo!");
                    return;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
            System.out.println();
        }
    }

    private static void exibirMenu() {
        System.out.println("===== TODO LIST =====");
        System.out.println("1) Adicionar tarefa");
        System.out.println("2) Listar tarefas");
        System.out.println("3) Marcar tarefa como concluída");
        System.out.println("4) Desmarcar tarefa");
        System.out.println("5) Remover tarefa");
        System.out.println("6) Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            return opcao;
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    private static void adicionarTarefa() {
        System.out.print("Digite o título da tarefa: ");
        String titulo = scanner.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("Erro: O título não pode estar vazio!");
            return;
        }

        Tarefa novaTarefa = new Tarefa(proximoId++, titulo);
        tarefas.add(novaTarefa);
        System.out.println("Tarefa adicionada com sucesso! ID: " + novaTarefa.id);
    }

    private static void listarTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada.");
            return;
        }

        System.out.println("\n--- LISTA DE TAREFAS ---");
        for (Tarefa tarefa : tarefas) {
            String status = tarefa.concluida ? "[X]" : "[ ]";
            System.out.println(status + " " + tarefa.id + " - " + tarefa.titulo);
        }
    }

    private static void marcarTarefaConcluida() {
        System.out.print("Digite o ID da tarefa para marcar como concluída: ");
        int id = lerId();

        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa == null) {
            System.out.println("Erro: Tarefa com ID " + id + " não encontrada!");
            return;
        }

        if (tarefa.concluida) {
            System.out.println("A tarefa já está marcada como concluída!");
        } else {
            tarefa.marcarConcluida();
            System.out.println("Tarefa marcada como concluída com sucesso!");
        }
    }

    private static void desmarcarTarefa() {
        System.out.print("Digite o ID da tarefa para desmarcar: ");
        int id = lerId();

        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa == null) {
            System.out.println("Erro: Tarefa com ID " + id + " não encontrada!");
            return;
        }

        if (!tarefa.concluida) {
            System.out.println("A tarefa já está desmarcada!");
        } else {
            tarefa.desmarcarConcluida();
            System.out.println("Tarefa desmarcada com sucesso!");
        }
    }

    private static void removerTarefa() {
        System.out.print("Digite o ID da tarefa para remover: ");
        int id = lerId();

        Tarefa tarefa = buscarTarefaPorId(id);
        if (tarefa == null) {
            System.out.println("Erro: Tarefa com ID " + id + " não encontrada!");
            return;
        }

        tarefas.remove(tarefa);
        System.out.println("Tarefa removida com sucesso!");
    }

    private static int lerId() {
        try {
            int id = scanner.nextInt();
            scanner.nextLine();
            return id;
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    private static Tarefa buscarTarefaPorId(int id) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.id == id) {
                return tarefa;
            }
        }
        return null;
    }
}