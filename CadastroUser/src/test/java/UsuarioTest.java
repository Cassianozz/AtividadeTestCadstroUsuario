import br.com.lanche.cadastrouser.CadastroUsuario;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioTest {

    @Test
    public void deveTestarCadastroComDadosValidos() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("João Silva", "joao@email.com", 25);

        Assertions.assertTrue(resultado);
    }

    @Test
    public void deveTestarCadastroComNomeVazio() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("", "teste@email.com", 20);

        Assertions.assertFalse(resultado);
    }

    @Test
    public void deveTestarCadastroComNomeNulo() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser(null, "teste@email.com", 20);

        Assertions.assertFalse(resultado);
    }

    @Test
    public void deveTestarCadastroComEmailVazio() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Maria Santos", "", 30);

        Assertions.assertFalse(resultado);
    }

    @Test
    public void deveTestarCadastroComEmailNulo() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Carlos Oliveira", null, 35);

        Assertions.assertFalse(resultado);
    }

    @Test
    public void deveTestarCadastroComEmailSemArroba() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Ana Paula", "anaemail.com", 22);

        Assertions.assertFalse(resultado);
    }

    @Test
    public void deveTestarCadastroComEmailFormatoInvalido() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Pedro Alves", "pedro@email", 28);

        Assertions.assertFalse(resultado);
    }

    @Test
    public void deveTestarCadastroComIdadeMenorQue18() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Lucas Silva", "lucas@email.com", 17);

        Assertions.assertFalse(resultado);
    }

    @Test
    public void deveTestarCadastroComIdadeIgual18() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Juliana Costa", "juliana@email.com", 18);

        Assertions.assertTrue(resultado);
    }

    @Test
    public void deveTestarCadastroComEmailComEspacos() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Roberto Souza", "  roberto@email.com  ", 45);

        Assertions.assertTrue(resultado);
    }

    @Test
    public void deveTestarCadastroComEmailValidoComPonto() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Mariana Lima", "mariana.lima@empresa.com", 32);

        Assertions.assertTrue(resultado);
    }


    @Test
    public void deveTestarCadastroComNomeComEspacos() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("  João  ", "joao@email.com", 25);

        Assertions.assertTrue(resultado);
    }

    @Test
    public void deveTestarCadastroComIdadeMaiorQue18() {
        CadastroUsuario cadastro = new CadastroUsuario();

        boolean resultado = cadastro.cadastrarUser("Idoso Teste", "idoso@email.com", 80);

        Assertions.assertTrue(resultado);
    }

}