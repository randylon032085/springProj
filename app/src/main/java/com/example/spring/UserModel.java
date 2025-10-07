package com.example.spring;

public class UserModel {
    private String name;
    private String email;
    private Long id;

    public UserModel(){

    }

    public UserModel(String name, String email){
        this.name = name ;
        this.email = email ;
    }

    public UserModel (String name, String email, long id){
        this.name = name;
        this.email = email;
        this.id = id;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setId(long id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;

    }

    public Long getId (){
        return id;
    }
}
