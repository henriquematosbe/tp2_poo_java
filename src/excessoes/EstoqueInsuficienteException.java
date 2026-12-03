package excessoes;

/** Lançada quando se tenta usar/reservar mais unidades do que existem em estoque. */
public class EstoqueInsuficienteException extends LojaException {

  public EstoqueInsuficienteException(String mensagem) {
    super(mensagem);
  }

  public EstoqueInsuficienteException(String nomeProduto, int solicitada, int disponivel) {
    super("Estoque insuficiente para \"" + nomeProduto + "\": solicitado "
        + solicitada + ", disponível " + disponivel + ".");
  }
}