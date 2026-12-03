package excessoes;

/**
 * Exceção-base (checked) de todos os erros de regra de negócio da loja.
 * Permite tratar qualquer erro da loja com um único catch (LojaException),
 * ou tratar cada caso separadamente nas subclasses.
 */
public class LojaException extends Exception {

  public LojaException(String mensagem) {
    super(mensagem);
  }
}