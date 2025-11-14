package clustereddata.dtos;

import lombok.*;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransactionDTO {
    private String idTransaction;
    private String fromIsoCode;
    private String toIsoCode;
    private Timestamp timestamp;
    private double amount;
}