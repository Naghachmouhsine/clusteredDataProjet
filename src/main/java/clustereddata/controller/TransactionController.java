package clustereddata.controller;

import clustereddata.dtos.TransactionDTO;
import clustereddata.requetResponse.ResponseTransaction;
import clustereddata.services.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/transaction")
class TransactionController {

    public final TransactionService  transactionService;
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<List<ResponseTransaction>> createTransaction(@RequestBody List<TransactionDTO> transactions) {
        List<ResponseTransaction> responseTransactions = transactionService.saveTransactions(transactions);
        // System.out.println(1/0); // pour tester les Globale exeption handler
        return ResponseEntity.ok().body(responseTransactions);
    }



}
