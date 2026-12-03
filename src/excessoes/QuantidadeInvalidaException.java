package excessoes;

/** Lançada quando a quantidade informada é zero ou negativa. */
public class QuantidadeInvalidaException extends LojaException {

  public QuantidadeInvalidaException(int quantidade) {
    super("Quantidade inválida: " + quantidade + ". Informe um valor maior que zero.");
  }
}