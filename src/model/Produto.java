package model;

public class Produto {
    private Integer id;
    private String nome;
    private Double preco;
    private int quatidadeEstoque;

    // Construtor sem ID (usado quando vamos inserir um produto novo no banco)
    public Produto(String nome, Double preco, int quatidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quatidadeEstoque = quatidadeEstoque;
    }

    // Construtor com ID (usado quando buscamos o produto do banco)
    public Produto(Integer id, String nome, Double preco, int quatidadeEstoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quatidadeEstoque = quatidadeEstoque;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public int getQuatidadeEstoque() {
        return quatidadeEstoque;
    }

    public void setQuatidadeEstoque(int quatidadeEstoque) {
        this.quatidadeEstoque = quatidadeEstoque;
    }

    // regras de negocio

    public void adicionarEstoque(int quantidade){
        if(quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        }
        this.quatidadeEstoque += quantidade;
    }

    public void baixarEstoque(int quantidade){
        if(quantidade <= 0){
            throw new IllegalArgumentException("A quantidade precisa ser maior que zero");
        }
        if (quantidade > this.quatidadeEstoque){
            // Regra principal: não deixa o estoque ficar negativo
            throw new IllegalArgumentException("Erro: Estoque insuficiente. Estoque atual "  + this.quatidadeEstoque);
        }
        this.quatidadeEstoque -= quantidade;
    }
}
