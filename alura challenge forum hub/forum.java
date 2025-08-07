import java.util.ArrayList;
import java.util.Scanner;

class Topico {
    String titulo;
    String usuario;
    String comentario;

    public Topico(String titulo, String usuario, String comentario) {
        this.titulo = titulo;
        this.usuario = usuario;
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + ", Usuário: " + usuario + ", Comentário: " + comentario;
    }
}

public class GerenciadorTopicos {
    private static ArrayList<Topico> topicos = new ArrayList<>();
    private static String usuario;
    private static String senha;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome de usuário: ");
        usuario = scanner.nextLine();
        System.out.print("Digite sua senha: ");
        senha = scanner.nextLine();

        int opcao;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Listar todos os tópicos");
            System.out.println("2. Listar um tópico específico");
            System.out.println("3. Registrar tópico");
            System.out.println("4. Atualizar tópico");
            System.out.println("5. Deletar tópico");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    listarTopicos();
                    break;
                case 2:
                    System.out.print("Digite o título do tópico desejado: ");
                    String titulo = scanner.nextLine();
                    listarTopicoEspecifico(titulo);
                    break;
                case 3:
                    registrarTopico(scanner);
                    break;
                case 4:
                    atualizarTopico(scanner);
                    break;
                case 5:
                    deletarTopico(scanner);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void listarTopicos() {
        if (topicos.isEmpty()) {
            System.out.println("Nenhum tópico registrado.");
        } else {
            for (Topico topico : topicos) {
                System.out.println(topico);
            }
        }
    }

    private static void listarTopicoEspecifico(String titulo) {
        for (Topico topico : topicos) {
            if (topico.titulo.equalsIgnoreCase(titulo)) {
                System.out.println(topico);
                return;
            }
        }
        System.out.println("Tópico não encontrado.");
    }

    private static void registrarTopico(Scanner scanner) {
        System.out.print("Digite o título do tópico: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite o comentário: ");
        String comentario = scanner.nextLine();
        topicos.add(new Topico(titulo, usuario, comentario));
        System.out.println("Tópico registrado com sucesso.");
    }

    private static void atualizarTopico(Scanner scanner) {
        System.out.print("Digite o título do tópico que deseja atualizar: ");
        String titulo = scanner.nextLine();
        for (Topico topico : topicos) {
            if (topico.titulo.equalsIgnoreCase(titulo) && topico.usuario.equals(usuario)) {
                System.out.print("Digite o novo comentário: ");
                String novoComentario = scanner.nextLine();
                topico.comentario = novoComentario;
                System.out.println("Tópico atualizado com sucesso.");
                return;
            }
        }
        System.out.println("Tópico não encontrado ou você não tem permissão para atualizar.");
    }

    private static void deletarTopico(Scanner scanner) {
        System.out.print("Digite o título do tópico que deseja deletar: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite sua senha para confirmar a exclusão: ");
        String senhaConfirmacao = scanner.nextLine();

        if (!senhaConfirmacao.equals(senha)) {
            System.out.println("Senha incorreta. Exclusão cancelada.");
            return;
        }

        for (int i = 0; i < topicos.size(); i++) {
            if (topicos.get(i).titulo.equalsIgnoreCase(titulo) && topicos.get(i).usuario.equals(usuario)) {
                topicos.remove(i);
                System.out.println("Tópico deletado com sucesso.");
                return;
            }
        }
        System.out.println("Tópico não encontrado ou você não tem permissão para deletar.");
    }
}
