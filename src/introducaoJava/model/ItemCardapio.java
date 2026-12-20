package introducaoJava.model;

// objetos, classes , atributos e metodos
public class ItemCardapio {
    // atributos
    private int id;
    private int categoria;
    private String nome;
    private String descricao;
    private boolean emPromocao;
    private double preco;
    private double precoPromocional;


    //construtor
    protected ItemCardapio(int id, int categoria, String nome, String descricao, boolean emPromocao, double preco, double precoPromocional) {
        this.id = id;
        this.categoria = categoria;
        this.nome = nome;
        this.descricao = descricao;
        this.emPromocao = emPromocao;
        this.preco = preco;
        this.precoPromocional = precoPromocional;
    }

    // metodo calcular desconto
    public double calcularDesconto() {
        if (emPromocao) {
            return (preco - precoPromocional) / preco * 100;
        } else {
            return 0.0;
        }
    }
    //calcular imposto para produtos 10%
    public double calcularImposto() {
        return preco * 0.10;
    }
    // metodo listar Cardapio
    public void listarCardapio() {
        IO.println("ID: " + id);
        IO.println("Categoria: " + CategoriaCardapio.values()[categoria - 1]);
        IO.println("Nome: " + nome);
        IO.println("Descrição: " + descricao);
        if (emPromocao) {
            IO.println("Preço Original: R$ " + String.format("%.2f", preco));
            IO.println("Preço promocional: R$ " + String.format("%.2f", precoPromocional));
            IO.println("Percentual de desconto: " + String.format("%.2f", calcularDesconto()) + "%");
        } else {
            IO.println("Preço: R$ " + String.format("%.2f", preco));
        }
        IO.println("Imposto: R$ " + String.format("%.2f", calcularImposto()));
        IO.println("-----------------------------");
    }

    public int getId() {
        return id;
    }
}
