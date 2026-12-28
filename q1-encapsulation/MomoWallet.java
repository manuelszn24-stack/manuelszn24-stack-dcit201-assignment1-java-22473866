// Name: Emmanuel Oforiquaye
// Student ID: 22473866
// Question: 1 - Encapsulation
public class MomoWallet{
    public static final double DAILY_LIMIT =5000.0;
    private String ownerName;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private final String phoneNumber;
    private int transactionCount;
    public MomoWallet( String ownerName, String pin, String phoneNumber){
        if(!phoneNumber.matches("0[0-9]{9}")){
            throw new IllegalArgumentException("Invalid Phone Number");
        }
        if(!pin.matches("[0-9]{4}")){
            throw new IllegalArgumentException("Invalid Pin");
        }
        this.ownerName=ownerName;
        this.pin=pin;
        this.phoneNumber=phoneNumber;
        this.balance=0;
        this.withdrawnToday=0.0;
        this.transactionCount=0;
    }
   public boolean deposit (double amount){
        if (amount <= 0)
        return false;
        balance +=amount;
        transactionCount++;
        return true;
    }
    public boolean withdraw(double amount , String pin){
        if(!pin.equals(this.pin)){
        return false;
    }
    if(amount <= 0){
    return false;
    }
    if (amount > balance){
        return false;
    }
    if (withdrawnToday + amount > DAILY_LIMIT){
        return false;
    }
    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;
    return true;
    }
    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to==null){
        return false;
        }
        if (to==this){
            return false;
        }
        if (amount <= 0) {
        return false;
        }
        if (!withdraw(amount, pin)) {
        return false;
        }
        return to.deposit(amount);
    }
    public boolean changePin(String oldPin, String newPin) {
    if (!oldPin.equals(this.pin)) {
        return false;
    }
    if (!newPin.matches("[0-9]{4}")) {
        return false;
    }
    this.pin = newPin;
    return true;
}
public String getOwnerName() {
    return ownerName;
}
public String getPhoneNumber() {
    return phoneNumber;
}
public double getBalance() {
    return balance;
}
public int getTransactionCount() {
    return transactionCount;
}
public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
}
@Override
public String toString() {
    return ownerName + " (" + getMaskedPhone() + "): GHS "
            + String.format("%.2f", balance);
}

}