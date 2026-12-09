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

    // metodo listar Cardapio
    void listarCardapio() {
        IO.println("ID: " + id);
        IO.println("Categoria: " + categoria);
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

}

void main(){

    ItemCardapio item1 = new ItemCardapio();
    item1.id = 1;
    item1.categoria = 4;
    item1.nome = "Refresco do Chaves";
    item1.descricao = "Um delicioso refresco de frutas, feito com ingredientes naturais e saborosos.";
    item1.emPromocao = false;
    item1.preco = 2.99  ;
 
    ItemCardapio item2 = new ItemCardapio();
    item2.id = 2;
    item2.categoria = 2;
    item2.nome = "Sanduiche de Presunto do Chaves";
    item2.descricao = "Um delicioso sanduiche de presunto, feito com pão fresco e ingredientes de qualidade.";
    item2.emPromocao = true;
    item2.preco = 3.50;
    item2.precoPromocional = 2.99;

    //Liste todos os itens do cardapio com for each
    ItemCardapio[] cardapio = {item1, item2};
    for (ItemCardapio item : cardapio) {
        item.listarCardapio();
    }
}
    
