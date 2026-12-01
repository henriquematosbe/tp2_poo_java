//interface ou classe abstrata
package modelo;


public abstract class ProdutoDigital extends Produto{
  public ProdutoDigital(String nome,long codigo, String descricao,String categoria,Double preco) {
    super(nome,codigo,descricao,categoria,preco);
  }

  @Override
  public String getCategoria(){
    return "Produto Digital";
  }
  @Override
  public  boolean temEstoque(int quantidade){
    return true; // sempre viai ter;
  }
  @Override
  public String getEstoqueDisponivel(){
    return "Estoque ilimitado";
  }

}

