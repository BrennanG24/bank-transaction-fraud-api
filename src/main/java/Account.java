import java.math.BigDecimal;

public class Account {
    private final String ownerName;
    private BigDecimal balance = BigDecimal.ZERO;

    public Account(String ownerName){
        this.ownerName = ownerName;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public BigDecimal getBalance(){
        return balance;
    }
    public void deposit(BigDecimal amount){
        balance = balance.add(amount);
    }

}

