package br.com.loja.model;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

public class Carrinho implements Serializable {
    public static class Item implements Serializable {
        private final Produto produto;
        private int quantidade;
        Item(Produto p) { produto = p; }
        public Produto getProduto() { return produto; }
        public int getQuantidade() { return quantidade; }
        public BigDecimal getSubtotal() { return produto.getPreco().multiply(BigDecimal.valueOf(quantidade)); }
    }
    private final Map<Integer, Item> itens = new LinkedHashMap<>();

    public synchronized void adicionar(Produto p) { itens.computeIfAbsent(p.getId(), k -> new Item(p)).quantidade++; }
    public synchronized void remover(int id) { itens.remove(id); }
    public synchronized void limpar() { itens.clear(); }
    public synchronized List<Item> getItens() { return new ArrayList<>(itens.values()); }
    public synchronized boolean isVazio() { return itens.isEmpty(); }
    public synchronized BigDecimal getTotal() {
        return itens.values().stream().map(Item::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
