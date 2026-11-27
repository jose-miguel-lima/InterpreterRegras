public class Cliente {
    private boolean vip;
    private boolean inadimplente;

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public boolean isInadimplente() {
        return inadimplente;
    }

    public void setInadimplente(boolean inadimplente) {
        this.inadimplente = inadimplente;
    }

    public boolean temDesconto() {
        return Loja.verificarDesconto(this.vip, this.inadimplente);
    }
}
