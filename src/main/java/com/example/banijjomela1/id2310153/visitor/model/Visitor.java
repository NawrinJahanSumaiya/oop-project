package com.example.banijjomela1.id2310153.visitor.model;
import com.example.banijjomela1.id2310153.User;
public class Visitor extends User { public Visitor(String id,String name,String password){super(id,name,password);} @Override public String getDashboardName(){return "Visitor Dashboard";} @Override public String toString(){return "Visitor: "+super.toString();} }
