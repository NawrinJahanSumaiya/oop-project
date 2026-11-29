package com.example.banijjomela1.id2310153.visitor.model;
import java.io.Serializable; import java.time.LocalDate; import java.time.LocalDateTime;
public class Ticket implements Serializable {
 private static final long serialVersionUID=1L; private String ticketID,visitorID,visitorName,phone; private TicketType ticketType; private int quantity; private double totalPrice; private LocalDate purchaseDate; private TicketStatus status; private LocalDateTime entryTime;
 public Ticket(String id,String vID,String name,String phone,TicketType type,int qty){ticketID=id;visitorID=vID;setVisitorName(name);setPhone(phone);setTicketType(type);setQuantity(qty);purchaseDate=LocalDate.now();status=TicketStatus.VALID;}
 public String getTicketID(){return ticketID;} public String getVisitorID(){return visitorID;} public String getVisitorName(){return visitorName;} public String getPhone(){return phone;} public TicketType getTicketType(){return ticketType;} public int getQuantity(){return quantity;} public double getTotalPrice(){return totalPrice;} public LocalDate getPurchaseDate(){return purchaseDate;} public TicketStatus getStatus(){return status;} public LocalDateTime getEntryTime(){return entryTime;}
 public void setVisitorName(String n){if(n==null||!n.trim().matches("[\\p{L} ]+"))throw new IllegalArgumentException("Name must contain letters and spaces only");visitorName=n.trim();}
 public void setPhone(String p){if(p==null||!p.matches("[0-9]{11}"))throw new IllegalArgumentException("Phone must be exactly 11 digits");phone=p;}
 public void setTicketType(TicketType t){if(t==null)throw new IllegalArgumentException("Select a ticket type");ticketType=t;if(quantity>0)totalPrice=t.getPrice()*quantity;}
 public void setQuantity(int q){if(q<1||q>10)throw new IllegalArgumentException("Quantity must be between 1 and 10");quantity=q;if(ticketType!=null)totalPrice=ticketType.getPrice()*q;}
 public void setStatus(TicketStatus s){status=s;} public void markUsed(){if(status!=TicketStatus.VALID)throw new IllegalStateException("Only valid tickets can be used");status=TicketStatus.USED;entryTime=LocalDateTime.now();}
 @Override public String toString(){return ticketID+" | "+visitorName+" | "+ticketType+" | Qty: "+quantity+" | Tk "+totalPrice+" | "+status;}
}
