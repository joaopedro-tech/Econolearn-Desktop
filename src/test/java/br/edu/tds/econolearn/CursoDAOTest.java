package br.edu.tds.econolearn;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class CursoDAOTest {

    @Test
    public void deveExecutarTodoOCicloCRUDComSucesso() {
        CursoDAO dao = new CursoDAO();
        
        // Nome único para garantir que não vamos confundir com cursos reais do seu banco
        String nomeTeste = "Curso Teste Automatizado - JUnit";
        String nomeAtualizado = "Curso Teste - Nome Alterado";

        // ------------------------------------------------------------
        // 1. TESTAR CADASTRO (C de CRUD)
        // ------------------------------------------------------------
        Curso novoCurso = new Curso();
        novoCurso.setNome(nomeTeste);
        novoCurso.setDescricao("Descrição do curso de teste automatizado.");
        novoCurso.setIcone_url("teste_icone.png");

        // Executa o cadastro (sua DAO vai exibir no console se deu certo)
        dao.cadastrar(novoCurso);

        // ------------------------------------------------------------
        // 2. TESTAR LEITURA / LISTAGEM (R de CRUD)
        // ------------------------------------------------------------
        List<Curso> lista = dao.listarCursos();
        
        // Procuramos o nosso curso de teste na lista que veio do banco
        Curso cursoDoBanco = lista.stream()
                .filter(c -> nomeTeste.equals(c.getNome()))
                .findFirst()
                .orElse(null);

        // Validações: O curso precisa ter sido encontrado e o ID não pode ser zero
        assertNotNull(cursoDoBanco, "O curso cadastrado deveria ter sido encontrado no banco.");
        assertTrue(cursoDoBanco.getId() > 0, "O banco deveria ter gerado um ID auto-incremento.");
        assertEquals("Descrição do curso de teste automatizado.", cursoDoBanco.getDescricao());

        // ------------------------------------------------------------
        // 3. TESTAR ATUALIZAÇÃO (U de CRUD)
        // ------------------------------------------------------------
        // Modificamos os dados do objeto que recuperamos do banco (ele já tem o ID correto)
        cursoDoBanco.setNome(nomeAtualizado);
        cursoDoBanco.setDescricao("Nova descrição atualizada.");

        dao.atualizar(cursoDoBanco);

        // Buscamos a lista novamente para verificar se mudou mesmo
        List<Curso> listaAposAtualizacao = dao.listarCursos();
        Curso cursoAtualizadoDoBanco = listaAposAtualizacao.stream()
                .filter(c -> cursoDoBanco.getId() == c.getId())
                .findFirst()
                .orElse(null);

        assertNotNull(cursoAtualizadoDoBanco);
        assertEquals(nomeAtualizado, cursoAtualizadoDoBanco.getNome());
        assertEquals("Nova descrição atualizada.", cursoAtualizadoDoBanco.getDescricao());

        // ------------------------------------------------------------
        // 4. TESTAR EXCLUSÃO E LIMPEZA (D de CRUD)
        // ------------------------------------------------------------
        // Para não deixar sujeira no seu banco de dados, excluímos o curso que criamos
        dao.excluir(cursoAtualizadoDoBanco.getId());

        // Verificação final: Garante que ele sumiu do banco de dados
        List<Curso> listaFinal = dao.listarCursos();
        boolean aindaExiste = listaFinal.stream()
                .anyMatch(c -> c.getId() == cursoAtualizadoDoBanco.getId());

        assertFalse(aindaExiste, "O curso de teste deveria ter sido removido do banco.");
    }
}