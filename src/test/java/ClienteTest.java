import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveTerDescontoClienteVipInadimplente() {
        Cliente cliente = new Cliente();
        cliente.setVip(true);
        cliente.setInadimplente(true);

        assertEquals(true, cliente.temDesconto());
    }

    @Test
    void deveTerDescontoClienteComumAdimplente() {
        Cliente cliente = new Cliente();
        cliente.setVip(false);
        cliente.setInadimplente(false);

        assertEquals(true, cliente.temDesconto());
    }

    @Test
    void naoDeveTerDescontoClienteComumInadimplente() {
        Cliente cliente = new Cliente();
        cliente.setVip(false);
        cliente.setInadimplente(true);

        assertEquals(false, cliente.temDesconto());
    }

}
