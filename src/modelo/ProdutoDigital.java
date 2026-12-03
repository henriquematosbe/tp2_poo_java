//interface ou classe abstrata
package modelo;


public abstract class ProdutoDigital extends Produto{
  public double tamanhoArquivo;
  public String linkDownload;
  public ProdutoDigital(String nome,long codigo, String descricao,String categoria,double preco,double tamanhoArquivo, String linkDownload){
    super(nome,codigo,descricao,categoria,preco);
    this.tamanhoArquivo = tamanhoArquivo;
    this.linkDownload = linkDownload;
  }

  @Override
  public String getCategoria(){
    return "Produto Digital";
  }
  @Override
  public  boolean temEstoque(int quantidade){
    return true; // sempre vai ter;
  }
  @Override
  public String getEstoqueDisponivel(){
    return "Estoque ilimitado";
  }

}

