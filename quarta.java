class No{
    String tarefa;
    int prioridade;
    No proximo;
    No(String Novatarefa, int prioridadeNew){
        tarefa = Novatarefa;
        prioridade = prioridadeNew;
        proximo = null;
    }
}
class PilhaMono{
    No topo;
    int contador;
    PilhaMono(){
        topo = null;
        contador = 0;
    }
    void push(String mensagem, int prioridade){
        No item = new No(mensagem, prioridade);
        if (topo == null){
            topo = item;
            contador++;
        } else if (item.prioridade<1 || item.prioridade>10) {
            System.out.println("prioridadde deve ser entre 1 e 10");
        } else if (item.prioridade>=topo.prioridade) {
            item.proximo = topo;
            topo = item;
            contador++;
            
        }else{
            System.out.println("rejeitado, prioridade "+item.prioridade+"< "+topo.prioridade);
        }
    }
    void pop(){
        System.out.println("removendo o topo: "+topo.tarefa);
        topo = topo.proximo;
        contador--;
    }
    void display(){
        No atual = topo;
        while (atual!= null){
            System.out.println(atual.tarefa+", prioridade: "+atual.prioridade);
            atual = atual.proximo;
        }
    }
    int count(){
        return contador;
    }
    String peek(){
        return topo.tarefa;
    }
    void isEmpty(){
        if (topo==null){
            System.out.println("Está vazia");
        }else{
            System.out.println("tem valores");
        }
    }
}


public class teste {
    static void main() {
    PilhaMono pilha = new PilhaMono();
    pilha.push("escovar os dentes", 5);
    pilha.push("estudar", 6);
    pilha.push("comer", 8);
    pilha.push("jogar", 3);
    pilha.pop();
    pilha.display();
    System.out.println(pilha.peek());
    System.out.println(pilha.count());
    pilha.isEmpty();
    }
}
