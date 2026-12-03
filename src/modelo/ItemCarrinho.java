package modelo;

/** Um produto com a quantidade desejada dentro do carrinho. */
public class ItemCarrinho {
  private final Produto produto;
  private int quantidade;

  public ItemCarrinho(Produto produto, int quantidade) {
    this.produto = produto;
    this.quantidade = quantidade;
  }

  public Produto getProduto() { return produto; }
  public int getQuantidade() { return quantidade; }
  void setQuantidade(int quantidade) { this.quantidade = quantidade; } // só o carrinho altera

  public double getSubtotal() {
    return produto.getPreco() * quantidade;
  }
}