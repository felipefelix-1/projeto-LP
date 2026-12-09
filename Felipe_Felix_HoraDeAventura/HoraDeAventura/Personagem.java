/**
 * Req. 1 e Req. 6: entidade principal do sistema (classe abstrata herdada por Heroi, Vilao e Criatura).
 * Dois personagens sao iguais quando possuem o mesmo nome (ignorando maiusculas/minusculas).
 */
public abstract class Personagem {
    private String nome;
    private String reino;
    private String habilidade;

    public Personagem(String nome, String reino, String habilidade) {
        this.nome = nome;
        this.reino = reino;
        this.habilidade = habilidade;
    }

    public String getNome() { return nome; }
    public String getReino() { return reino; }
    public String getHabilidade() { return habilidade; }

    public abstract String getTipo();      // HEROI, VILAO, CRIATURA
    public abstract String getDetalhe();   // campo extra de cada subclasse
    public abstract String apresentar();   // frase tipica do personagem

    /** Linha gravada no arquivo de texto (campos separados por ';'). */
    public String toLinhaArquivo() {
        return getTipo() + ";" + nome + ";" + reino + ";" + habilidade + ";" + getDetalhe();
    }

    @Override
    public int hashCode() {
        return nome.toLowerCase().hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Personagem)) return false;
        Personagem outro = (Personagem) obj;
        return nome.equalsIgnoreCase(outro.nome);
    }

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + nome + " | Reino: " + reino
                + " | Habilidade: " + habilidade + " | " + getDetalhe();
    }
}
