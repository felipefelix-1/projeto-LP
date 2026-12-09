import java.util.List;
import java.util.Scanner;

/** Req. 5: menu em modo texto. Req. 3: tratamento da excecao com try/catch. */
public class Main {
    private static final String ARQUIVO = "personagens.txt";
    private static final Scanner sc = new Scanner(System.in);
    private static final RepositorioPersonagens repo = new RepositorioPersonagensArrayList();

    public static void main(String[] args) {
        try {
            repo.carregar(ARQUIVO);
            System.out.println("Dados carregados de " + ARQUIVO);
        } catch (PersonagemException e) {
            System.out.println("Aviso: " + e.getMessage());
        }

        int opcao;
        do {
            System.out.println("\n===== HORA DE AVENTURA - Enciclopedia de Ooo =====");
            System.out.println("1 - Cadastrar personagem");
            System.out.println("2 - Pesquisar personagem");
            System.out.println("3 - Remover personagem");
            System.out.println("4 - Listar todos os personagens");
            System.out.println("5 - Salvar dados");
            System.out.println("0 - Sair (salva automaticamente)");
            System.out.print("Escolha: ");
            opcao = lerInt();

            try {
                switch (opcao) {
                    case 1: cadastrar(); break;
                    case 2: pesquisar(); break;
                    case 3: remover(); break;
                    case 4: listar(); break;
                    case 5: repo.salvar(ARQUIVO); System.out.println("Dados salvos!"); break;
                    case 0: repo.salvar(ARQUIVO); System.out.println("Dados salvos. Ate a proxima aventura!"); break;
                    default: System.out.println("Opcao invalida.");
                }
            } catch (PersonagemException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private static void cadastrar() throws PersonagemException {
        System.out.println("Tipo: 1-Heroi  2-Vilao  3-Criatura");
        System.out.print("Escolha: ");
        int tipo = lerInt();
        String nome = ler("Nome: ");
        String reino = ler("Reino/Local: ");
        String hab = ler("Habilidade: ");
        Personagem p;
        switch (tipo) {
            case 1: p = new Heroi(nome, reino, hab, ler("Arma: ")); break;
            case 2: p = new Vilao(nome, reino, hab, ler("Plano maligno: ")); break;
            case 3: p = new Criatura(nome, reino, hab, ler("Especie: ")); break;
            default: throw new PersonagemException("Tipo invalido.");
        }
        repo.cadastrar(p);
        System.out.println("Personagem cadastrado!");
    }

    private static void pesquisar() throws PersonagemException {
        Personagem p = repo.pesquisar(ler("Nome: "));
        System.out.println(p);
        System.out.println(p.apresentar());
    }

    private static void remover() throws PersonagemException {
        repo.remover(ler("Nome: "));
        System.out.println("Personagem removido.");
    }

    private static void listar() {
        List<Personagem> lista = repo.listar();
        if (lista.isEmpty()) System.out.println("Nenhum personagem cadastrado.");
        for (Personagem p : lista) System.out.println(p);
    }

    private static String ler(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim().replace(";", ",");   // ';' e o separador do arquivo
    }

    private static int lerInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
