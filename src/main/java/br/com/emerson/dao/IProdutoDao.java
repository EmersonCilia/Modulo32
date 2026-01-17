
package br.com.emerson.dao;

import br.com.emerson.domain.Produto;

import java.util.List;

public interface IProdutoDao {

	public Produto cadastrar(Produto produto);

	public void excluir(Produto produto);

	public List<Produto> buscarTodos();
}
