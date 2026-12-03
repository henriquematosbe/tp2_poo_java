package modelo;

import excessoes.EstoqueInsuficienteException;

/**
 * Classe abstrata base dos produtos da loja (herança + polimorfismo).
 * O tipo (físico/digital) e as regras de estoque ficam nas subclasses.
 */
public abstract class Produto {
  private final long codigo;
  private String nome;
  private String descricao;
  private String categoria;
  private double preco;

  public Produto(String nome, long codigo, String descricao, String categoria, double preco) {
    this.nome = nome;
    this.codigo = codigo;
    this.descricao = descricao;
    this.categoria = categoria;
    setPreco(preco);
  }

  /** Retorna "Físico" ou "Digital" (cada filha implementa). */
  public abstract String getTipo();

  /** Há estoque para essa quantidade? */
  public abstract boolean temEstoque(int quantidade);

  /** Unidades disponíveis (digital: Integer.MAX_VALUE = ilimitado). */
  public abstract int getEstoqueDisponivel();

  /** Texto do estoque para exibir na interface. */
  public abstract String getEstoqueTexto();

  /** Retira unidades do estoque (ao finalizar pedido). */
  public abstract void baixarEstoque(int quantidade) throws EstoqueInsuficienteException;

  /** Devolve unidades ao estoque (ao cancelar pedido). */
  public abstract void reporEstoque(int quantidade);

  // ---- getters ----
  public long getCodigo() { return codigo; }
  public String getNome() { return nome; }
  public String getDescricao() { return descricao; }
  public String getCategoria() { return categoria; }
  public double getPreco() { return preco; }

  // ---- setters (usados pelo administrador) ----
  public void setNome(String nome) { this.nome = nome; }
  public void setDescricao(String descricao) { this.descricao = descricao; }
  public void setCategoria(String categoria) { this.categoria = categoria; }

  public void setPreco(double preco) {
    if (preco < 0) {
      throw new IllegalArgumentException("O preço não pode ser negativo.");
    }
    this.preco = preco;
  }

  @Override
  public String toString() {
    return "[" + codigo + "] " + nome + " (" + getTipo() + ")";
  }
}