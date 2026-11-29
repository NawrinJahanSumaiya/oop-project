package com.example.banijjomela1.id2310153.visitor.model;
public enum TicketType { REGULAR(100), VIP(500), CHILD(50); private final double price; TicketType(double p){price=p;} public double getPrice(){return price;} @Override public String toString(){return name()+" - Tk "+price;} }
