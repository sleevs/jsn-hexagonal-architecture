package br.com.mses.domain.model;

import java.util.ArrayList;

public class StackModelB {
    
    private ArrayList<Integer> stack ;

    public StackModelB (){
        stack = new ArrayList<>();
    }

    public boolean empty(){
       return stack.isEmpty();
    }

    public void push(Integer data){
        stack.add(data);
    }

    public Integer pop(){

        if(empty()){
            return -1 ;
        }

        return stack.remove(stack.size() - 1);
    }

    public Integer top(){

        if(empty()){
            return -1;
        }
        return stack.get(stack.size() -1);
    }
}
