package clustereddata.services;

import clustereddata.dtos.TransactionDTO;
import clustereddata.entities.TransactionEntity;
import clustereddata.mappers.MapperTransaction;
import clustereddata.models.CodeIso;
import clustereddata.repo.TransactionRepository;
import clustereddata.requetResponse.ResponseTransaction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CodeIsoService codeIsoService;
    private final MapperTransaction mapperTransaction;
    public TransactionService(TransactionRepository transactionRepository, CodeIsoService codeIsoService, MapperTransaction mapperTransaction) {
        this.transactionRepository = transactionRepository;
        this.codeIsoService = codeIsoService;
        this.mapperTransaction = mapperTransaction;

    }

    public List<TransactionDTO> getTransactions() {
        return transactionRepository.findAll()
                .stream().map(mapperTransaction::toTransactionDTO)
                .toList();
    }

    public List<ResponseTransaction> saveTransactions(List<TransactionDTO> transactionDTOs) {
        List<ResponseTransaction> responses = new ArrayList<>();

        //la list des ids des transactoin deja traité, pour eviter la duplication des transaction
        //intialiser par les transaction sauvgarder dans la base données
        List<String> transactionIds =new ArrayList<>(
                                      getTransactions().stream()
                                     .map(TransactionDTO::getIdTransaction)
                                     .toList()
                                  );

        for (TransactionDTO dto : transactionDTOs) {

            List<String> errors = new ArrayList<>();

            if(transactionIds.contains(dto.getIdTransaction())) {
                responses.add(new ResponseTransaction(dto,false,"Transaction avec id "+dto.getIdTransaction()+" deja exist"));
                continue;
            }

            // Validation ISO source
            if (!codeIsoService.isExist(dto.getFromIsoCode())) {
                errors.add("IsoCode Source non disponible pour l'instant");
            }

            // Validation ISO destination
            if (!codeIsoService.isExist(dto.getToIsoCode())) {
                errors.add("IsoCode Destination non disponible pour l'instant");
            }

            // ISO doivent être différents
            if (dto.getFromIsoCode().equals(dto.getToIsoCode())) {
                errors.add("IsoCode Source et IsoCode Destination doivent être différents");
            }

            boolean valid = errors.isEmpty();

            responses.add(new ResponseTransaction(dto, valid, valid ? "Transaction valide" : String.join(" | ", errors))
            );

            if (valid) {
                transactionRepository.save(mapperTransaction.toTransactionEntity(dto));
                transactionIds.add(dto.getIdTransaction());
            }
        }

        return responses;
    }

}
