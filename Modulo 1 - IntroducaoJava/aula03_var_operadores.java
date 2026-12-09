aula03_var_operadorest Categoria = 2;
    int id = 1;
    String nome = "Sanduiche de Presunto do Chaves";
    String descricao = "Um delicioso sanduiche de presunto, feito com pão fresco e ingredientes de qualidade.";
    boolean emPromocao = true;
    double preco = 3.50;
    double precoPromocional = 2.99;
    double percentualDesconto = (preco - precoPromocional) / preco * 100;


    switch (Categoria) {
        case 1:
            IO.println("Você selecionou a categoria de Entradas.");
            break;
        case 2:
            IO.println("Você selecionou a categoria de Pratos Principais.");
            break;
        case 3:
            IO.println("Você selecionou a categoria de Sobremesas.");
            break;
        case 4:
            IO.println("Você selecionou a categoria de Bebidas.");
            break;
        default:
            IO.println("Categoria inválida.");
    }

    IO.println("ID do sanduiche: " + id);
    IO.println("Nome: " + nome);
    IO.println("Descrição: " + descricao);


    if (emPromocao) {
        IO.println("Aproveite a promoção e adquira o sanduiche com desconto!");
        IO.println("O preço promocional é de R$ " + String.format("%.2f", precoPromocional));
        IO.println("Percentual de desconto: " + String.format("%.2f", percentualDesconto) + "%");
    } else {
        IO.println("Preço: R$ " + String.format("%.2f", preco));
 
    }

}

