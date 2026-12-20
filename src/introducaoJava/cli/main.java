import introducaoJava.model.ItemCardapio;
import introducaoJava.model.Cardapio;

void main() {
    Cardapio cardapio = new Cardapio();

    IO.println("Escolha uma opção:\n1 - Listar cardápio completo\n2 - Consultar item por ID\n");
    int opcao = Integer.parseInt(IO.readln("Digite Opção: "));

    if (opcao == 1) {
        for (ItemCardapio item : cardapio.Cardapio) {
            item.listarCardapio();
        }
    } else if (opcao == 2) {
        int idItem = Integer.parseInt(IO.readln("informe o ID do item que deseja consultar: "));

        for (ItemCardapio item : cardapio.Cardapio) {
            if (item.getId() == idItem) {
                item.listarCardapio();
                break;
            }
        }
    }

}