public class Vilao extends Personagem {
    private String planoMaligno;

    public Vilao(String nome, String reino, String habilidade, String planoMaligno) {
        super(nome, reino, habilidade);
        this.planoMaligno = planoMaligno;
    }

    @Override public String getTipo() { return "VILAO"; }
    @Override public String getDetalhe() { return planoMaligno; }
    @Override public String apresentar() { return getNome() + ": Muahaha! Meu plano: " + planoMaligno; }
}
