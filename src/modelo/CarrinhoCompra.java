package modelo;

import excessoes.EstoqueInsuficienteException;
import excessoes.ProdutoNaoEncontradoException;
import excessoes.QuantidadeInvalidaException;
import pagamentos.FormaPagamento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Carrinho de compras do cliente.
 * Os itens ficam numa coleção (LinkedHashMap: chave = código do produto,
 * mantendo a ordem em que foram adicionados).
 */
public class CarrinhoCompra {

  public static final double FRETE_BASE = 5.0;
  public static final double FRETE_POR_KG = 2.0;
  public static final double LIMITE_FRETE_GRATIS = 300.0;

  private final Map<Long, ItemCarrinho> itens = new LinkedHashMap<>();

  /** Adiciona um produto (ou soma à quantidade já existente), respeitando o estoque. */
  public void adicionar(Produto produto, int quantidade)
      throws QuantidadeInvalidaException, EstoqueInsuficienteException {
    if (quantidade <= 0) {
      throw new QuantidadeInvalidaException(quantidade);
    }
    ItemCarrinho existente = itens.get(produto.getCodigo());
    int novaQuantidade = quantidade + (existente == null ? 0 : existente.getQuantidade());
    verificarEstoque(produto, novaQuantidade);

    if (existente == null) {
      itens.put(produto.getCodigo(), new ItemCarrinho(produto, quantidade));
    } else {
      existente.setQuantidade(novaQuantidade);
    }
  }

  /** Define a nova quantidade de um item que já está no carrinho. */
  public void alterarQuantidade(long codigoProduto, int novaQuantidade)
      throws ProdutoNaoEncontradoException, QuantidadeInvalidaException, EstoqueInsuficienteException {
    ItemCarrinho item = itens.get(codigoProduto);
    if (item == null) {
      throw new ProdutoNaoEncontradoException(codigoProduto);
    }
    if (novaQuantidade <= 0) {
      throw new QuantidadeInvalidaException(novaQuantidade);
    }
    verificarEstoque(item.getProduto(), novaQuantidade);
    item.setQuantidade(novaQuantidade);
  }

  /** Remove o item do carrinho. */
  public void remover(long codigoProduto) throws ProdutoNaoEncontradoException {
    if (itens.remove(codigoProduto) == null) {
      throw new ProdutoNaoEncontradoException(codigoProduto);
    }
  }

  public void limpar() {
    itens.clear();
  }

  public boolean isVazio() {
    return itens.isEmpty();
  }

  /** Lista somente-leitura dos itens (encapsulamento: ninguém altera o Map por fora). */
  public List<ItemCarrinho> getItens() {
    return Collections.unmodifiableList(new ArrayList<>(itens.values()));
  }

  public double calcularSubtotal() {
    double subtotal = 0;
    for (ItemCarrinho item : itens.values()) {
      subtotal += item.getSubtotal();
    }
    return subtotal;
  }

  /**
   * Frete do pedido: R$ 5,00 + R$ 2,00 por kg dos produtos físicos.
   * Grátis se o subtotal for >= R$ 300,00 ou se só houver produtos digitais.
   */
  public double calcularFrete() {
    boolean temFisico = false;
    double pesoTotal = 0;

    for (ItemCarrinho item : itens.values()) {
      Produto p = item.getProduto();
      if (p instanceof ProdutoFisico) {
        ProdutoFisico fisico = (ProdutoFisico) p; // DOWNCASTING: só o físico tem peso
        temFisico = true;
        pesoTotal += fisico.getPeso() * item.getQuantidade();
      }
    }

    if (!temFisico || calcularSubtotal() >= LIMITE_FRETE_GRATIS) {
      return 0.0;
    }
    return FRETE_BASE + FRETE_POR_KG * pesoTotal;
  }

  /** Total final com a forma de pagamento escolhida (desconto do Pix, juros do cartão...). */
  public double calcularTotal(FormaPagamento forma) {
    return forma.calcularTotal(calcularSubtotal() + calcularFrete());
  }

  private void verificarEstoque(Produto produto, int quantidade) throws EstoqueInsuficienteException {
    if (!produto.temEstoque(quantidade)) {
      throw new EstoqueInsuficienteException(produto.getNome(), quantidade, produto.getEstoqueDisponivel());
    }
  }
}