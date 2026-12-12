package br.com.mses.domain.model;

import java.util.LinkedList;
import java.util.Queue;

public class StackModelC {
 
    
    private Queue<Integer> q1;
    private Queue<Integer> q2;
    

    public StackModelC(){

        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }


    public void push(Integer data){

        q2.offer(data);

        while(!q1.isEmpty()){
            q2.offer(q1.poll());
        }

        Queue<Integer> temp =  q1;

        q1 = q2;
        q2 = temp;
    }

    public Integer pop(){

        if(q1.isEmpty()){
            return -1;
        }
        return q1.poll();
    }

    public Integer top(){

        if(q1.isEmpty()){
            return -1;
        }
        return q1.peek();
    }

    public void list(){

        while(top() != -1){
            System.out.println();
        }
    }
}
