package br.com.emerson;

import br.com.emerson.dao.IProdutoDao;
import br.com.emerson.dao.ProdutoDao;
import br.com.emerson.domain.Produto;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.Assert.*;

public class ProdutoTest {

	private IProdutoDao produtoDAO;

	@Before
	public void setup() {
		produtoDAO = new ProdutoDao();
	}

	@After
	public void cleanup() {
		produtoDAO.buscarTodos().forEach(produtoDAO::excluir);
	}

	private Produto criarProduto(String codigo) {
		Produto produto = new Produto();
		produto.setCodigo(codigo);
		produto.setNome("Produto " + codigo);
		produto.setValor(new BigDecimal("199.90"));
		return produto;
	}

	@Test
	public void cadastrar() {
		Produto produto = criarProduto("A1");

		Produto salvo = produtoDAO.cadastrar(produto);

		assertNotNull(salvo);
		assertNotNull(salvo.getId());
	}

	@Test
	public void buscarTodos() {
		produtoDAO.cadastrar(criarProduto("Produto1"));
		produtoDAO.cadastrar(criarProduto("Produto2"));

		List<Produto> produtos = produtoDAO.buscarTodos();

		assertNotNull(produtos);
		assertEquals(2, produtos.size());
	}

	@Test
	public void excluir() {
		Produto produto = produtoDAO.cadastrar(criarProduto("Produto1"));

		produtoDAO.excluir(produto);

		List<Produto> produtos = produtoDAO.buscarTodos();
		assertTrue(produtos.isEmpty());
	}
}
