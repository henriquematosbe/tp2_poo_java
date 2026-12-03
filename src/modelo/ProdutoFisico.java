package modelo;

import excessoes.EstoqueInsuficienteException;

/** Produto físico: tem peso (usado no frete) e estoque limitado. */
public class ProdutoFisico extends Produto {
  private double peso; // em kg
  private int estoque;

  public ProdutoFisico(String nome, long codigo, String descricao, String categoria,
                       double preco, double peso, int estoque) {
    super(nome, codigo, descricao, categoria, preco);
    this.peso = peso;
    this.estoque = estoque;
  }

  public double getPeso() { return peso; }
  public void setPeso(double peso) { this.peso = peso; }
  public void setEstoque(int estoque) { this.estoque = estoque; }

  @Override
  public String getTipo() {
    return "Físico";
  }

  @Override
  public boolean temEstoque(int quantidade) {
    return quantidade <= estoque;
  }

  @Override
  public int getEstoqueDisponivel() {
    return estoque;
  }

  @Override
  public String getEstoqueTexto() {
    return estoque + " un.";
  }

  @Override
  public void baixarEstoque(int quantidade) throws EstoqueInsuficienteException {
    if (!temEstoque(quantidade)) {
      throw new EstoqueInsuficienteException(getNome(), quantidade, estoque);
    }
    estoque -= quantidade;
  }

  @Override
  public void reporEstoque(int quantidade) {
    estoque += quantidade;
  }
}