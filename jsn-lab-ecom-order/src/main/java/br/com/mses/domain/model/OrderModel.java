package br.com.mses.domain.model;

import java.math.BigDecimal;
import java.util.List;

import br.com.mses.domain.constants.ModelConstants;


/*


🟩 Epic 1 — Manages Exam  by admin 
🟩 Features 1 - Admin manages ( Exam) CRUD
🟩 USER STORIES (Small, actionable requirements)


USE CASE
Input→Business Rules : <validar, formato, obrigatório>
  The system 
  verify if the input have a string as subject with size X 
  if this condition is correct the input is Ok.

Processing → Acceptance Criteria :
  Given : The system recives from the Admin a valid input to a new record
  When : the system registry a new Exam in the databse.
  Then : is generate a new record of Exame with a ID.

Output→Business Rules : <formato, conteúdo>
  Get a ID with a new Exam recorded
  list all Exam recoded 
  list alll Exam an the questions and answers associaates to them .



*/
public class OrderModel {
    
    private Long id;
    private String status;
    private String email;
    private Long userId;
    private String address;
    List<OrderItem> itens;
    private BigDecimal total ;
    
    
    private OrderModel(Long id, String status, Long userId,String email , String address, List<OrderItem> itens, BigDecimal total) {
        this.id = id;
        this.status = status;
        this.userId = userId;
        this.address = address;
        this.itens = itens;
        this.total = total;
        this.email = email;
    }


    public static OrderModel create(Long id,  Long userId , String email ,String address , List<OrderItem> itens) {
        
        if(itens.isEmpty()  ){
            throw new IllegalArgumentException("Order Id cannot Itens null");
        }

        /*
        Essa é a forma ideal. Nós usamos o .map() para extrair o valor do item (como o preço) e o
         .reduce() para somar os valores, iniciando em zero (BigDecimal.ZERO).
        */
        BigDecimal calculate = itens.stream()
        .map(OrderItem::value)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

        

        return new OrderModel(id ,ModelConstants.NEW_ORDER.getValue() , userId , email , address,  itens, calculate );
    }



    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public Long getUserId() {
        return userId;
    }

    public String getAddress() {
        return address;
    }

    public List<OrderItem> getItens() {
        return itens;
    }

    public BigDecimal getTotal() {
        return total;
    }


    public String getEmail() {
        return email;
    }

    



}
