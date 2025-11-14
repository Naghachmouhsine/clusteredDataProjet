package clustereddata.requetResponse;

import clustereddata.dtos.TransactionDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class ResponseTransaction {

    private TransactionDTO transactionDTO;
    private boolean isValid;
    private String motif; //si isValid=false doit faire le motif


}
