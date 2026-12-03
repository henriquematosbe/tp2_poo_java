package modelo;

/** Produto digital: tem tamanho de arquivo e link de download; estoque ilimitado, sem frete. */
public class ProdutoDigital extends Produto {
  private double tamanhoMb;
  private String linkDownload;

  public ProdutoDigital(String nome, long codigo, String descricao, String categoria,
                        double preco, double tamanhoMb, String linkDownload) {
    super(nome, codigo, descricao, categoria, preco);
    this.tamanhoMb = tamanhoMb;
    this.linkDownload = linkDownload;
  }

  public double getTamanhoMb() { return tamanhoMb; }
  public String getLinkDownload() { return linkDownload; }
  public void setTamanhoMb(double tamanhoMb) { this.tamanhoMb = tamanhoMb; }
  public void setLinkDownload(String linkDownload) { this.linkDownload = linkDownload; }

  @Override
  public String getTipo() {
    return "Digital";
  }

  @Override
  public boolean temEstoque(int quantidade) {
    return true; // estoque ilimitado
  }

  @Override
  public int getEstoqueDisponivel() {
    return Integer.MAX_VALUE;
  }

  @Override
  public String getEstoqueTexto() {
    return "Ilimitado";
  }

  @Override
  public void baixarEstoque(int quantidade) {
    // estoque ilimitado: nada a fazer
  }

  @Override
  public void reporEstoque(int quantidade) {
    // estoque ilimitado: nada a fazer
  }
}