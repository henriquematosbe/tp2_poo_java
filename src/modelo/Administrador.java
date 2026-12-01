package modelo;



public class Administrador extends PerfilUsuario{
  public Administrador(String login ,String senha,String nome ){
    super(login,senha,nome); // quanto tem parametros , tem usar esse super , construtor sem parametros java chama o comando.
  }
  @Override
  public String getPerfil(){
    return "ADMIN";
  }
  // terminar as permissoes , no tp










}