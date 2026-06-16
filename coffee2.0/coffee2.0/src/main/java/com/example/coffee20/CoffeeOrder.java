package com.example.coffee20;

public class CoffeeOrder {
    private Integer id;
    private String name;
    private String ctype;

    public CoffeeOrder() {
    }
    public CoffeeOrder(Integer id, String name, String ctype){
        this.id=id;
        this.name=name;
        this.ctype=ctype;
    }
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getCtype(){
        return ctype;
    }
    public void setCtype(String ctype){
        this.ctype=ctype;
    }
}
