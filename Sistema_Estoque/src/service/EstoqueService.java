package service;

import exception.RegraNegocioException;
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

  public void cadastrar(String nome, double preco, int quantidade, String categoria) throws RegraNegocioException {
    if (nome == null || nome.trim().isEmpty()) {
      throw new RegraNegocioException("O nome do produto não pode estar vazio!");
    }
    if (localizarIndice(nome) != -1) {
      throw new RegraNegocioException("Já existe um produto cadastrado com este nome!");
    }
    if (preco <= 0) {
      throw new RegraNegocioException("O preço do produto deve ser maior que zero!");
    }
    if (quantidade < 0) {
      throw new RegraNegocioException("A quantidade inicial não pode ser negativa!");
    }
    if ((categoria == null || categoria.trim().isEmpty())) {
      throw new RegraNegocioException("A categoria do produto não pode estar vazia!");
    }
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

  public void alterar(String nomeAtual, String novoNome, double novoPreco, int novaQuantidade,
      String novaCategoria) throws RegraNegocioException {
    int indice = localizarIndice(nomeAtual);
    if (indice == -1) {
      throw new RegraNegocioException("Produto não encontrado!");
    }
    if (novoNome == null || novoNome.trim().isEmpty()) {
      throw new RegraNegocioException("Produto não pode ter o nome vazio.");
    }
    if (!novoNome.equalsIgnoreCase(nomeAtual) && localizarIndice(novoNome) != -1) {
      throw new RegraNegocioException("Produto já existente, utilize outro nome.");
    }
    if (novoPreco <= 0) {
      throw new RegraNegocioException("O preço não pode estar zerado!");
    }
    if (novaQuantidade < 0) {
      throw new RegraNegocioException("Quantidade inválida!");
    }
    if (novaCategoria == null || novaCategoria.trim().isEmpty()) {
      throw new RegraNegocioException("Produto não pode ter categoria vazia!");
    }
      estoque.set(indice, new Produto(novoNome, novoPreco, novaQuantidade, novaCategoria));
      produtoDAO.atualizarArquivo(estoque);
  }

  public void remover(String nome) throws RegraNegocioException {
    int indice = localizarIndice(nome);
    if (indice == -1) {
      throw new RegraNegocioException("Produto não encontrado para remoção.");
    }

    estoque.remove(indice);
    produtoDAO.atualizarArquivo(estoque);
  }

  public void registrarEntrada(String nome, int quantidade) throws RegraNegocioException {
    int indice = localizarIndice(nome);
    if (indice == -1) {
      throw new RegraNegocioException("Produto não encontrado!");
    }
    if (quantidade <= 0) {
      throw new RegraNegocioException("Quantidade inválida!");
    }
      estoque.get(indice).adicionarEstoque(quantidade);
      produtoDAO.atualizarArquivo(estoque);
  }

  public void registrarSaida(String nome, int quantidade) throws RegraNegocioException {
    int indice = localizarIndice(nome);
    if (indice == -1) {
      throw new RegraNegocioException("Produto não encontrado!");
    }
    if (quantidade <= 0) {
      throw new RegraNegocioException("Quantidade inválida!");
    }
    if (quantidade > estoque.get(indice).getQuantidade()) {
      throw new RegraNegocioException("Saldo insuficiente em estoque!");
    }
      estoque.get(indice).removerEstoque(quantidade);
      produtoDAO.atualizarArquivo(estoque); 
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