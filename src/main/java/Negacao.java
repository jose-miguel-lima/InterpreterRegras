public class Negacao implements InterpretadorExpressao {

    private InterpretadorExpressao expressao;

    public Negacao (InterpretadorExpressao expressao) {
        this.expressao = expressao;
    }

    public boolean interpretar() {
        return !expressao.interpretar();
    }
}
