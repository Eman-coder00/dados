class Pilha{
    int[] valores;
    int tamanho;
    Pilha(){
        valores = new int[5];
        tamanho = 0;
    }
    void push(int novoValor){
        if (tamanho<valores.length){
            valores[tamanho] = novoValor;
            tamanho++;
        }else{
            expand();
            valores[tamanho] = novoValor;
            tamanho++;
        }

    }
    void pop(){
        if (tamanho == 0){
            System.out.println("pilha vazia");
        }else{
            valores[tamanho - 1] = 0;
            tamanho--;
        }
    }
    public int peek(){
        return valores[tamanho-1];
    }
    void isEmpty(){
        if(tamanho==0){
            System.out.println("pilha vazia");
        }else{
            System.out.println("fila com "+(tamanho)+" itens");
        }
    }
    void exibir(){
        for(int c : valores){
            System.out.println(c);
        }
    }
    void expand(){
        int[] nova = new int[valores.length*2];
        for (int i = 0; i<valores.length;i++ ){
            nova[i] = valores[i];
        }
        valores = nova;
    }
}

public class terceiro {
    static void main() {
        Pilha pilha = new Pilha();
        pilha.push(1);
        pilha.push(2);
        pilha.push(3);
        pilha.push(4);
        pilha.push(5);
        pilha.push(6);
        pilha.pop();
        pilha.exibir();
        pilha.isEmpty();
        System.out.println(pilha.peek());
    }
}
