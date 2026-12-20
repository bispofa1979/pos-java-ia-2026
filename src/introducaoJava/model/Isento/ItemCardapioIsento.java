package introducaoJava.model.Isento;

import introducaoJava.model.ItemCardapio;

public class ItemCardapioIsento extends ItemCardapio {
    public ItemCardapioIsento(int id, int categoria, String nome, String descricao, boolean emPromocao, double preco, double precoPromocional) {
        super(id, categoria, nome, descricao, emPromocao, preco, precoPromocional);
    }
    @Override
    public double calcularImposto() {
        return 0.0;
    }

}
