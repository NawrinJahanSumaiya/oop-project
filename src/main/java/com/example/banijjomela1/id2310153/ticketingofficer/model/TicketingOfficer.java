package com.example.banijjomela1.id2310153.ticketingofficer.model;
import com.example.banijjomela1.id2310153.User;
public class TicketingOfficer extends User {public TicketingOfficer(String id,String name,String password){super(id,name,password);} @Override public String getDashboardName(){return "Ticketing Officer Dashboard";} @Override public String toString(){return "Ticketing Officer: "+super.toString();} }
