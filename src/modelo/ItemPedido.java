package modelo;

/** Item de um pedido finalizado: guarda o preço da época da compra. */
public class ItemPedido {
  private final Produto produto;
  private final int quantidade;
  private final double precoUnitario;

  public ItemPedido(Produto produto, int quantidade) {
    this.produto = produto;
    this.quantidade = quantidade;
    this.precoUnitario = produto.getPreco(); // "congela" o preço
  }

  public Produto getProduto() { return produto; }
  public int getQuantidade() { return quantidade; }
  public double getPrecoUnitario() { return precoUnitario; }
  public double getSubtotal() { return precoUnitario * quantidade; }

  @Override
  public String toString() {
    return String.format("%dx %s - %s", quantidade, produto.getNome(),
        Pedido.formatarMoeda(getSubtotal()));
  }
}