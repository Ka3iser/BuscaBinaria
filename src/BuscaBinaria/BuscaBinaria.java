package BuscaBinaria;

public class BuscaBinaria {

    private int busca[];
    private int contador = 0;

    public BuscaBinaria(int tamanho){
        busca = new int[tamanho];
    }

    public void listar(int elemento){
        if (!listacheia()) {
            busca[contador] = elemento;
            contador++;
            System.out.println(String.format("O elemento %s foi adicionado a lista!", elemento));
        }
    }

    public void buscaBinaria(int elemento){
        int inicio = 0;
        int fim = busca.length - 1;
        boolean valorEncontrado = false;

        while(inicio <= fim) {
            int meio = (inicio + fim) / 2;
            if (busca[meio] == elemento) {
                System.out.println(String.format("Elemento encontrado na posição %d", meio));
                valorEncontrado = true;
                break;
            } else if (busca[meio] < elemento) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        if (!valorEncontrado){
            System.out.println("Valor não encotrado");
        }
    }

    private boolean listacheia() {
        return contador >= busca.length;
    }

}
