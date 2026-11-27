public class Loja {

    public static String regra = "vip OU NAO inadimplente";

    public static boolean verificarDesconto(boolean vip, boolean inadimplente) {
        String expressao;
        expressao = regra.replace("vip", vip ? "V" : "F");
        expressao = expressao.replace("inadimplente", inadimplente ? "V" : "F");
        InterpretadorExpressao interpretador = new InterpretadorExpressoesLogicas(expressao);
        return interpretador.interpretar();
    }
}
