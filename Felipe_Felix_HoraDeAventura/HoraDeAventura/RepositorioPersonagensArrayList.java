import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Req. 2 e 4: implementacao com ArrayList e persistencia com BufferedReader/BufferedWriter. */
public class RepositorioPersonagensArrayList implements RepositorioPersonagens {
    private ArrayList<Personagem> personagens = new ArrayList<>();

    @Override
    public void cadastrar(Personagem p) throws PersonagemException {
        if (personagens.contains(p)) {   // usa equals()
            throw new PersonagemException("Ja existe um personagem chamado '" + p.getNome() + "'.");
        }
        personagens.add(p);
    }

    @Override
    public Personagem pesquisar(String nome) throws PersonagemException {
        for (Personagem p : personagens) {
            if (p.getNome().equalsIgnoreCase(nome)) return p;
        }
        throw new PersonagemException("Personagem '" + nome + "' nao encontrado na Terra de Ooo.");
    }

    @Override
    public void remover(String nome) throws PersonagemException {
        Personagem p = pesquisar(nome);
        personagens.remove(p);
    }

    @Override
    public List<Personagem> listar() {
        return new ArrayList<>(personagens);
    }

    @Override
    public void salvar(String caminhoArquivo) throws PersonagemException {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(caminhoArquivo), StandardCharsets.UTF_8))) {
            for (Personagem p : personagens) {
                bw.write(p.toLinhaArquivo());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new PersonagemException("Erro ao salvar o arquivo: " + e.getMessage(), e);
        }
    }

    @Override
    public void carregar(String caminhoArquivo) throws PersonagemException {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) return;   // primeira execucao: comeca vazio
        personagens.clear();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;
                String[] c = linha.split(";", 5);
                if (c.length < 5) continue;   // ignora linhas mal formatadas
                Personagem p;
                switch (c[0]) {
                    case "HEROI":    p = new Heroi(c[1], c[2], c[3], c[4]); break;
                    case "VILAO":    p = new Vilao(c[1], c[2], c[3], c[4]); break;
                    case "CRIATURA": p = new Criatura(c[1], c[2], c[3], c[4]); break;
                    default: continue;
                }
                if (!personagens.contains(p)) personagens.add(p);
            }
        } catch (IOException e) {
            throw new PersonagemException("Erro ao ler o arquivo: " + e.getMessage(), e);
        }
    }
}
