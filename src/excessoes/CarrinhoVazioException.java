package excessoes;

/** Lançada ao tentar finalizar um pedido com o carrinho vazio. */
public class CarrinhoVazioException extends LojaException {

  public CarrinhoVazioException() {
    super("O carrinho está vazio. Adicione produtos antes de finalizar a compra.");
  }
}