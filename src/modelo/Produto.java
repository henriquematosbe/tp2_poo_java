//interface ou classe abstrata
package modelo;


public abstract class Produto{
  private final String nome;
  private final long codigo;
  private final String descricao;
  private final String categoria;
  private final Double preco;
  public Produto(String nome,long codigo, String descricao,String categoria,Double preco) {
    this.nome = nome;
    this.codigo = codigo;
    this.descricao = descricao;
    this.categoria = categoria;
    this.preco = preco;

  }//construtor

  public abstract String getCategoria(); //obrigando as filhas a implementar , retorna se e fisico ou digital

  public Long getCodigo(){
    return codigo;
  }
  public String getNome(){
    return nome;
  }
  public Double getPreco(){
    return preco;
  }
  public String getDescricao(){
    return descricao;
  }
  public String getCategoria(){
    return categoria;
  }
  //professor pediu polimorfismo
  public abstract boolean temEstoque(int quantidade);
   // cada uma implementa a sua;
  public abstract int getEstoqueDisponivel();

  public abstract Double CalcularFrete(int quantidade){
    return 0.0;   // classe produto digital , vai cair nisso , pois nao precisa sobrescrever , e digital nao tem frete.
  }


  // funcoes para o administrador

  public void setNome(String nome) {
  this.nome = nome; }
  public void setDescricao(String descricao) {
  this.descricao = descricao; }
  public void setCategoria(String categoria) {
  this.categoria = categoria; }
  public void setPreco(double preco){
  this.preco = preco; }
}

