import java.util.Arrays;
import java.util.Iterator;

public class InterpretadorExpressoesLogicas implements InterpretadorExpressao {

    private InterpretadorExpressao interpretadorInicial;

    public InterpretadorExpressoesLogicas(String contexto) {

        if (contexto.trim().isEmpty()) {
            throw new IllegalArgumentException("Expressão inválida");
        }
        Iterator<String> iterator = Arrays.asList(contexto.trim().split(" ")).iterator();

        InterpretadorExpressao esquerda = lerOperando(iterator);
        while (iterator.hasNext()) {
            String operador = iterator.next();
            if (!operador.equals("E") && !operador.equals("OU")) {
                throw new IllegalArgumentException("Expressão com elemento inválido");
            }
            InterpretadorExpressao direita = lerOperando(iterator);
            if (operador.equals("E")) {
                esquerda = new Conjuncao(esquerda, direita);
            } else {
                esquerda = new Disjuncao(esquerda, direita);
            }
        }
        interpretadorInicial = esquerda;
    }

    private InterpretadorExpressao lerOperando(Iterator<String> iterator) {
        if (!iterator.hasNext()) {
            throw new IllegalArgumentException("Expressão inválida");
        }
        String elemento = iterator.next();
        if (elemento.equals("V")) {
            return new Booleano(true);
        }
        if (elemento.equals("F")) {
            return new Booleano(false);
        }
        if (elemento.equals("NAO")) {
            return new Negacao(lerOperando(iterator));
        }
        throw new IllegalArgumentException("Expressão com elemento inválido");
    }

    public boolean interpretar() {
        return interpretadorInicial.interpretar();
    }
}
