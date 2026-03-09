class Fila{
    String[] itens;
    int tamanho;
    Fila(int capacidade){
        itens = new String[capacidade];
        tamanho = 0;
    }
    void enqueue(String novoItem){
        if (tamanho< itens.length){
            itens[tamanho] = novoItem;
            tamanho++;
        } else{
            System.out.println("ERRO");
        }
    }
    void dequeue(){
        for (int i = 1; i<itens.length; i++){
            itens[i-1] = itens[i];
        }
        itens[tamanho-1] = null;
        tamanho--;
    }
    void expand(){
        String[] nova = new String[itens.length*2];
        for (int i = 0; i<itens.length;i++ ){
            nova[i] = itens[i];
        }
        itens = nova;
    }
    void exibir(){
        for(String c: itens){
            System.out.println(c);
        }
    }
}

public class primeiro {
    static void main() {
        Fila fila = new Fila(5);
        fila.enqueue("eman");
        fila.enqueue("pedro");
        fila.enqueue("carlos");
        fila.dequeue();
        fila.expand();
        fila.exibir();
    }
}
