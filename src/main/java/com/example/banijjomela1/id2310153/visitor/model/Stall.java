package com.example.banijjomela1.id2310153.visitor.model;
import java.io.Serializable;
public class Stall implements Serializable {private static final long serialVersionUID=1L; private String stallID,stallName,category,location,exhibitorName,description;
 public Stall(String id,String n,String c,String l,String e,String d){stallID=id;stallName=n;category=c;location=l;exhibitorName=e;description=d;}
 public String getStallID(){return stallID;} public String getStallName(){return stallName;} public String getCategory(){return category;} public String getLocation(){return location;} public String getExhibitorName(){return exhibitorName;} public String getDescription(){return description;}
 public String getStallDetails(){return stallName+" | "+category+" | "+location+" | "+exhibitorName+" | "+description;} @Override public String toString(){return stallID+" - "+getStallDetails();} }
