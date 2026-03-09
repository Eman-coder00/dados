class Node {
    int valor;
    int prioridade;
    Node next;

    Node(int valorNovo, int prioridadeNovo) {
        valor = valorNovo;
        prioridade = prioridadeNovo;
        next = null;
    }
}

class FilaPrioridade {
    Node saida;
    int count;

    FilaPrioridade() {
        saida = null;
        count = 0;
    }


    void enqueue(int valor, int prioridade) {
        Node novo = new Node(valor, prioridade);

        if (saida == null || prioridade > saida.prioridade) {
            // insere no início
            novo.next = saida;
            saida = novo;
        } else {

            Node atual = saida;
            while (atual.next != null && atual.next.prioridade >= prioridade) {
                atual = atual.next;
            }
            novo.next = atual.next;
            atual.next = novo;
        }
        count++;
    }


    void dequeue() {
        if (saida == null) {
            System.out.println("Fila vazia");
        } else {
            System.out.println("Removido: " + saida.valor + " (prioridade " + saida.prioridade + ")");
            saida = saida.next;
            count--;
        }
    }

    // Count: retorna quantidade de elementos
    int count() {
        return count;
    }


    void display() {
        if (saida == null) {
            System.out.println("Fila vazia");
            return;
        }
        Node atual = saida;
        System.out.print("Fila: ");
        while (atual != null) {
            System.out.print("[" + atual.valor + " | p=" + atual.prioridade + "] -> ");
            atual = atual.next;
        }
        System.out.println("null");
    }
}
public class segundo {
    static void main() {
                FilaPrioridade fila = new FilaPrioridade();

                fila.enqueue(10, 3);
                fila.enqueue(20, 5);
                fila.enqueue(30, 2);
                fila.enqueue(40, 7);
                fila.display();
                fila.dequeue();
                fila.display();
                System.out.println("Quantidade: " + fila.count());
    }
}
