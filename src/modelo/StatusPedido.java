package modelo;

/** Situação do pedido (a ordem do enum representa o fluxo normal). */
public enum StatusPedido {
  AGUARDANDO_PAGAMENTO("Aguardando pagamento"),
  PAGO("Pago"),
  ENVIADO("Enviado"),
  ENTREGUE("Entregue"),
  CANCELADO("Cancelado");

  private final String descricao;

  StatusPedido(String descricao) {
    this.descricao = descricao;
  }

  @Override
  public String toString() {
    return descricao;
  }
}