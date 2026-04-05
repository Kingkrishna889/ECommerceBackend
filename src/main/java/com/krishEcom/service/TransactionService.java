package com.krishEcom.service;

import com.krishEcom.model.Order;
import com.krishEcom.model.Seller;
import com.krishEcom.model.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction createTransaction(Order order);
    List<Transaction> getTransactionBySeller(Seller seller);
    List<Transaction>getAllTransactions();
}
