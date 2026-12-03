package excessoes;

/** Lançada quando o número de parcelas do cartão está fora do permitido (1 a 6). */
public class ParcelamentoInvalidoException extends LojaException {

  public ParcelamentoInvalidoException(int parcelas) {
    super("Parcelamento inválido: " + parcelas + "x. Escolha de 1 a 6 parcelas.");
  }
}