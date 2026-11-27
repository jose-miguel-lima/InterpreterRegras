public class Disjuncao implements InterpretadorExpressao {

    private InterpretadorExpressao esquerda;
    private InterpretadorExpressao direita;

    public Disjuncao (InterpretadorExpressao esquerda, InterpretadorExpressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    public boolean interpretar() {
        return esquerda.interpretar() || direita.interpretar();
    }
}
