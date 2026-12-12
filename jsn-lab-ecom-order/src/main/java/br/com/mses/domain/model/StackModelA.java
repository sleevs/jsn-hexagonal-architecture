package br.com.mses.domain.model;


/*
Implementar variação A : análise de Seleção
Quando usar cenário ideal?
Quando não usar cenário ruim?
Tradeoffs?
Comparação?
Escala bem?
Memória?

Complexidade prática?Implementar variação A : Análise de Crítica
Edge cases?
Gargalos?
Onde degrada?
Pior input?
Memory overhead?
Scaling problem?
Concorrência?
Latência?
Alternativa melhor?

Implementar variação A : Análise de INTERPRETAÇÃO
O que isso representa?
Qual ideia computacional profunda?

*/
public class StackModelA {

    private class Node{
        Integer value;
        Node next;

        public Node(int x){
            this.value = x;
        }
    }

    private Node top ;


    public void list(){

        Node corrent = top;
        while(corrent != null){
            System.out.println(corrent.value);
         corrent = corrent.next;
        }
    }

    public boolean empty(){
        return top == null;
    }

    public void push(Integer data){
        Node node = new Node(data);
        node.next = top;
        top = node;
    }

    public Integer pop(){

        if(top == null){
            return -1;
        }
        int val = top.value;
        this.top = top.next;
        return val;
    }

    public Integer top(){

        if(empty()){
            return -1;
        }
        return top.value;
    }


    public static void main(String [] args){

        StackModelA test = new StackModelA();
        test.push(22);
        test.push(14);
        test.push(39);
        test.list();
        test.pop();
        test.list();

    }


}
