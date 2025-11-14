package clustereddata.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.sql.Timestamp;

@Entity

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor

public class TransactionEntity {

    @Id
    private String idTransaction;
    private String fromIsoCode;
    private String toIsoCode;
    private Timestamp timestamp;
    private double amount;

}

