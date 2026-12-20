package introducaoJava.model;

import introducaoJava.model.Isento.ItemCardapioIsento;

public class Cardapio {
    ItemCardapio item1 = new ItemCardapio(1, 4  , "Refresco do Chaves", "Um delicioso refresco de frutas, feito com ingredientes naturais e saborosos.", false, 2.99, 0.0);

    ItemCardapioIsento item2 = new ItemCardapioIsento(2, 2, "Sanduiche de Presunto do Chaves", "Um delicioso sanduiche de presunto, feito com pão fresco e ingredientes de qualidade.", true, 3.50, 2.99);

    ItemCardapio item3 = new ItemCardapio(3, 2, "Torta de Frango da Dona Florinda", "Uma saborosa torta de frango, feita com ingredientes frescos e preparada com carinho.", true, 12.99, 10.99);

    ItemCardapioIsento item4 = new ItemCardapioIsento(4, 1, "Pipoca do Quico", "Uma refrescante pipoca, feita com milho de qualidade.", true, 4.99, 3.99);

    //Liste todos os itens do cardapio com for each
    public ItemCardapio[] Cardapio = {item1, item2, item3, item4};

}
