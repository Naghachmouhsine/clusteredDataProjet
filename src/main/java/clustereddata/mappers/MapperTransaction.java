package clustereddata.mappers;

import clustereddata.dtos.TransactionDTO;
import clustereddata.entities.TransactionEntity;
import org.springframework.stereotype.Component;


@Component
public class MapperTransaction {

    public TransactionEntity toTransactionEntity(TransactionDTO transactionDTO) {
        TransactionEntity transactionEntity = new TransactionEntity();
        transactionEntity.setIdTransaction(transactionDTO.getIdTransaction());
        transactionEntity.setFromIsoCode(transactionDTO.getFromIsoCode());
        transactionEntity.setToIsoCode(transactionDTO.getToIsoCode());
        transactionEntity.setTimestamp(transactionDTO.getTimestamp());
        transactionEntity.setAmount(transactionDTO.getAmount());
        return  transactionEntity;
    }

    public TransactionDTO toTransactionDTO(TransactionEntity transactionEntity) {
        TransactionDTO transactionDTO=new TransactionDTO();
        transactionDTO.setIdTransaction(transactionEntity.getIdTransaction());
        transactionDTO.setFromIsoCode(transactionEntity.getFromIsoCode());
        transactionDTO.setToIsoCode(transactionEntity.getToIsoCode());
        transactionDTO.setTimestamp(transactionEntity.getTimestamp());
        transactionDTO.setAmount(transactionEntity.getAmount());
        return transactionDTO;
    }

}
