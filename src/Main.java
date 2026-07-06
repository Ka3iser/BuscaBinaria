import BuscaBinaria.BuscaBinaria;

public class Main {
    public static void main(String[] args) {
        BuscaBinaria busca = new BuscaBinaria(7);

        busca.listar(1);
        busca.listar(3);
        busca.listar(5);
        busca.listar(7);
        busca.listar(9);
        busca.listar(11);
        busca.listar(13);


        busca.buscaBinaria(9);
    }
}