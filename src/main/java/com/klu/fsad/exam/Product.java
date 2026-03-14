package com.klu.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="product")

public class Product {

@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private int id;

private String name;
private String description;
private double price;
private int quantity;

public Product(){}

public Product(String name,String description,double price,int quantity){
this.name=name;
this.description=description;
this.price=price;
this.quantity=quantity;
}

public String toString(){
return name+" "+price+" "+quantity;
}

}