package com.example.banijjomela1.id2310153.ticketingofficer.model;
import java.io.Serializable; import java.time.LocalDate;
public class SalesReport implements Serializable {private static final long serialVersionUID=1L; private LocalDate reportDate; private int totalTickets,validTickets,usedTickets,cancelledTickets; private double totalRevenue;
 public SalesReport(LocalDate d,int total,int valid,int used,int cancelled,double revenue){reportDate=d;totalTickets=total;validTickets=valid;usedTickets=used;cancelledTickets=cancelled;totalRevenue=revenue;}
 public LocalDate getReportDate(){return reportDate;} public int getTotalTickets(){return totalTickets;} public int getValidTickets(){return validTickets;} public int getUsedTickets(){return usedTickets;} public int getCancelledTickets(){return cancelledTickets;} public double getTotalRevenue(){return totalRevenue;}
 @Override public String toString(){return "Sales Report: "+reportDate+"\nTickets: "+totalTickets+"\nValid: "+validTickets+"\nUsed: "+usedTickets+"\nCancelled: "+cancelledTickets+"\nRevenue: Tk "+totalRevenue;} }
