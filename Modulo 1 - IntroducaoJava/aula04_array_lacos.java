void main(){

    double[] preco = new double[4];
    preco[0] = 2.99;
    preco[1] = 3.50;
    preco[2] = 12.99;

    boolean[] emPromocao = {false, true, true, true};

    IO.println("preco do item 2: " + preco[1]);
    IO.println("numero de itens: " + preco.length);
    IO.println("item 2 em promocao: " + emPromocao[1]);

    //While
    int cont = 0;
    double soma = 0;
    while(cont < preco.length){
        soma = soma + preco[cont];
        cont++;
    }
    IO.println("soma dos precos: " + String.format("%.2f", soma));

    // Do While
    cont = 0;
    soma = 0;
    do {
        if (emPromocao[cont]) {
            soma = soma + preco[cont];
        }
        cont++;
    } while(cont < preco.length);
    IO.println("soma dos precos em promocao: " + String.format("%.2f", soma));

    //for
    for(int i = 0; i < preco.length; i++){
        IO.println("item " + (i+1) + " preco: " + String.format("%.2f", preco[i]));
    }

    //for each
    IO.println("Lista de precos:");
    int i = 0;
    for(double p : preco){
     
        i++;
        IO.println("preco " + i + ": " + String.format("%.2f", p));
    }   

    // achar primiero preco em promocao com for each e sua posicao
    i = 0;      
    for(int j = 0; j < preco.length; j++){
        if (emPromocao[j]) {
            IO.println("primeiro preco em promocao: " + String.format("%.2f", preco[j]));
            IO.println("posicao: " + (j+1));
            
            break;
        }
    }

}
