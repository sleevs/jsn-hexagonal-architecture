package br.com.mses.domain.constants;

 public enum ModelConstants {
    
     NEW_ORDER("PROCESSING ORDER"),
    CONFIRMED_ORDER("CONFIRM ORER"),
    CANCELED_ORDER("CONFIRM ORER"),
    CLOSED_ORDER("");

    private String value;

     ModelConstants(String value){
        this.value = value;
    }

    public String getValue(){
        return value;
    }


}
