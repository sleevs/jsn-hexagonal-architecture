package br.com.mses.domain.model;

import java.util.Stack;

/*
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', 
determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.


*/
public class ValidParentheses {

      public static boolean isBalanced(String s){

        Stack<Character> stack = new Stack<>();

        for(char c : s.toCharArray()){

          if(c == '(' || c == '{' || c== '['){
              stack.push(c);
          }
          else if(c == ')' || c == '}' || c == ']'){

            if(stack.isEmpty()){
              return false;
            }
              
            char top = stack.peek();
            if((c == ')' && top != '(' || c == '}' && top != '{' || c == ']' && top != '[')){
              return false;
            }

            stack.pop();
            
          }
         
        }

         return stack.isEmpty();
      }

      public static void main(String args []){

        String s = "[()()]{}";
        System.out.println(isBalanced(s));
      }
}
