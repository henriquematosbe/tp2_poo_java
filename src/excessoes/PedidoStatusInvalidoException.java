package excessoes;

/** Lançada quando uma operação (cancelar, mudar situação) não é permitida no status atual do pedido. */
public class PedidoStatusInvalidoException extends LojaException {

  public PedidoStatusInvalidoException(String mensagem) {
    super(mensagem);
  }
}