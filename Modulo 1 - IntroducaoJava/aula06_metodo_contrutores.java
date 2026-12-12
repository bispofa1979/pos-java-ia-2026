// objetos, classes , atributos e metodos 
class ItemCardapio  {
    // atributos
    int id;
    int categoria;
    String nome;
    String descricao;
    boolean emPromocao;
    double preco;   
    double precoPromocional;

    // metodo calcular desconto
    double calcularDesconto() {
        if (emPromocao) {
            return (preco - precoPromocional) / preco * 100;
        } else {
            return 0.0;
        }
    }

    //metodo obtem nome da categoria do item
    String obterNomeCategoria(int categoria) {
        switch (categoria) {
            case 1:
                return "Entradas";
            case 2:
                return "Pratos Principais";
            case 3:
                return "Sobremesas";
            case 4:
                return "Bebidas";
            default:
                return "Categoria desconhecida";
        }
    }


    // metodo listar Cardapio
    void listarCardapio() {
        IO.println("ID: " + id);
        IO.println("Categoria: " + obterNomeCategoria(categoria));
        IO.println("Nome: " + nome);
        IO.println("Descrição: " + descricao);
        if (emPromocao) {
            IO.println("Preço Original: R$ " + String.format("%.2f", preco));
            IO.println("Preço promocional: R$ " + String.format("%.2f", precoPromocional));
            IO.println("Percentual de desconto: " + String.format("%.2f", calcularDesconto()) + "%");
        } else {
            IO.println("Preço: R$ " + String.format("%.2f", preco));
        }
        IO.println("-----------------------------");
    }
    
    //construtor
    ItemCardapio(int id, int categoria, String nome, String descricao, boolean emPromocao, double preco, double precoPromocional) {
        this.id = id;
        this.categoria = categoria;
        this.nome = nome;
        this.descricao = descricao;
        this.emPromocao = emPromocao;
        this.preco = preco;
        this.precoPromocional = precoPromocional;
    }
}

void main(){

    ItemCardapio item1 = new ItemCardapio(1, 4, "Refresco do Chaves", "Um delicioso refresco de frutas, feito com ingredientes naturais e saborosos.", false, 2.99, 0.0);
 
    ItemCardapio item2 = new ItemCardapio(2, 2, "Sanduiche de Presunto do Chaves", "Um delicioso sanduiche de presunto, feito com pão fresco e ingredientes de qualidade.", true, 3.50, 2.99);

    ItemCardapio item3 = new ItemCardapio(3, 2, "Torta de Frango da Dona Florinda", "Uma saborosa torta de frango, feita com ingredientes frescos e preparada com carinho.", true, 12.99, 10.99);

    ItemCardapio item4 = new ItemCardapio(4, 1, "Pipoca do Quico", "Uma refrescante pipoca, feita com milho de qualidade.", true, 4.99, 3.99);


    //Liste todos os itens do cardapio com for each
    ItemCardapio[] cardapio = {item1, item2, item3, item4};
    for (ItemCardapio item : cardapio) {
        item.listarCardapio();
    }
}
    
