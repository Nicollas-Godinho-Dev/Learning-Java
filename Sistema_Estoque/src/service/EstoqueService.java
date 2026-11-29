package service;

import dao.ProdutoDAO;
import model.Produto;
import java.util.List;

public class EstoqueService {

  private ProdutoDAO produtoDAO;
  private List<Produto> estoque;

  public EstoqueService() {
    this.produtoDAO = new ProdutoDAO();
    this.estoque = produtoDAO.buscarTodos();
  }

  public void cadastrar(String nome, double preco, int quantidade, String categoria) {
    Produto novo = new Produto(nome, preco, quantidade, categoria);
    estoque.add(novo);
    produtoDAO.salvar(novo);
  }

  public List<Produto> listarTodos() {
    return estoque;
  }

  public Produto buscarPorNome(String nome) {
    int indice = localizarIndice(nome);
    if (indice != -1) {
      return estoque.get(indice);
    }
    return null;
  }

  public boolean alterar(String nomeAtual, String novoNome, double novoPreco, int novaQuantidade,
      String novaCategoria) {
    int indice = localizarIndice(nomeAtual);
    if (indice != -1) {
      estoque.set(indice, new Produto(novoNome, novoPreco, novaQuantidade, novaCategoria));
      produtoDAO.atualizarArquivo(estoque);
      return true;
    }
    return false;
  }

  public boolean remover(String nome) {
    int indice = localizarIndice(nome);
    if (indice != -1) {
      estoque.remove(indice);
      produtoDAO.atualizarArquivo(estoque);
      return true;
    }
    return false;
  }

  public boolean registrarEntrada(String nome, int quantidade) {
    int indice = localizarIndice(nome);
    if (indice != -1) {
      estoque.get(indice).adicionarEstoque(quantidade);
      produtoDAO.atualizarArquivo(estoque);
      return true;
    }
    return false;
  }

  public boolean registrarSaida(String nome, int quantidade) {
    int indice = localizarIndice(nome);
    if (indice != -1) {
      estoque.get(indice).removerEstoque(quantidade);
      produtoDAO.atualizarArquivo(estoque);
      return true;
    }
    return false;
  }

  private int localizarIndice(String nomeProcurado) {
    for (int i = 0; i < estoque.size(); i++) {
      if (nomeProcurado.equalsIgnoreCase(estoque.get(i).getNome())) {
        return i;
      }
    }
    return -1;
  }
}