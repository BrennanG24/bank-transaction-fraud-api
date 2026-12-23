import java.math.BigDecimal;

public class Account {
    private final String ownerName;
    private BigDecimal balance = BigDecimal.ZERO;

    public Account(String ownerName){
        this.ownerName = ownerName;
    }

};

