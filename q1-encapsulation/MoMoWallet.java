//Nissi Esar Bondzie, 22442322, Question 1
public class MoMoWallet{
private String ownerName;
private final String phoneNumber; 
private String pin;
private double balance;
 private double withdrawnToday;
 private int transactionCount; 
 public static final double DAILY_LIMIT=5000.0;     
public MoMoWallet( String ownerName, String phoneNumber, String pin){
this.ownerName= ownerName;
this.phoneNumber=phoneNumber;
this.pin=pin;
}
}