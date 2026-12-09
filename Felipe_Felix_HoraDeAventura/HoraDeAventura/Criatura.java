public class Criatura extends Personagem {
    private String especie;

    public Criatura(String nome, String reino, String habilidade, String especie) {
        super(nome, reino, habilidade);
        this.especie = especie;
    }

    @Override public String getTipo() { return "CRIATURA"; }
    @Override public String getDetalhe() { return especie; }
    @Override public String apresentar() { return getNome() + " (" + especie + ") faz um barulho estranho..."; }
}
