import org.example.ContaBancaria;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class ContaBancariaTest {

    private ContaBancaria conta;

    @BeforeAll
    static void setupAll() {
        System.out.println(" Iniciando testes da ContaBancaria... ");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println(" Todos os testes finalizados! ");
    }

    @BeforeEach
    void setup() {
        conta = new ContaBancaria(1000.0);
        System.out.println(" Novo teste iniciado ");
    }

    @AfterEach
    void tearDown() {
        System.out.println(" Teste finalizado ");
    }

    @Test
    void testDepositar() {
        conta.depositar(500);
        assertEquals(1500.0, conta.getSaldo());
    }

    @Test
    void testSacarValido() {
        conta.sacar(300);
        assertEquals(700.0, conta.getSaldo());
    }

    @Test
    void testSacarMaiorQueSaldo() {
        assertThrows(IllegalArgumentException.class, () -> conta.sacar(2000));
    }

}
