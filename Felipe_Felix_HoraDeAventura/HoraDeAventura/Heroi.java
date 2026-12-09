public class Heroi extends Personagem {
    private String arma;

    public Heroi(String nome, String reino, String habilidade, String arma) {
        super(nome, reino, habilidade);
        this.arma = arma;
    }

    @Override public String getTipo() { return "HEROI"; }
    @Override public String getDetalhe() { return arma; }
    @Override public String apresentar() { return getNome() + ": Vamos salvar o dia com " + arma + "!"; }
}
