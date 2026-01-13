package com.paulo.desafio.itau.controller;

import com.paulo.desafio.itau.service.TransactionService;
import com.paulo.desafio.itau.dto.TransactionDto;
import com.paulo.desafio.itau.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/transacao")
public class TransactionController {

    @Autowired
    public TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Void> createTransaction(@Validated @RequestBody TransactionDto transactionDto) {
        if(transactionDto.getDataHora().isAfter(OffsetDateTime.now())) {
            return ResponseEntity.unprocessableContent().build();
        }

        transactionService.addTransaction(new Transaction(transactionDto.getValor(), transactionDto.getDataHora()));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteTransactions() {
        transactionService.clearTransaction();
        return ResponseEntity.ok().build();
    }
}
