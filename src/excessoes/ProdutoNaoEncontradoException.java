package excessoes;

/** Lançada quando um produto procurado (ex.: no carrinho) não existe. */
public class ProdutoNaoEncontradoException extends LojaException {

  public ProdutoNaoEncontradoException(long codigo) {
    super("Produto de código " + codigo + " não encontrado.");
  }
}