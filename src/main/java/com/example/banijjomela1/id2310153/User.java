package com.example.banijjomela1.id2310153;
import java.io.Serializable;
public abstract class User implements Serializable {
 private static final long serialVersionUID=1L; private String userID,name,password;
 public User(String userID,String name,String password) { this.userID=userID; setName(name); setPassword(password); }
 public String getUserID(){return userID;} public String getName(){return name;} public String getPassword(){return password;}
 public void setName(String name){if(name==null||name.isBlank())throw new IllegalArgumentException("Name is required");this.name=name.trim();}
 public void setPassword(String password){if(password==null||password.isBlank())throw new IllegalArgumentException("Password is required");this.password=password;}
 public boolean logIn(String enteredPassword){return password.equals(enteredPassword);} public void logOut(){System.out.println(name+" logged out");}
 public abstract String getDashboardName(); @Override public String toString(){return userID+" - "+name;}
}
