package org.example.src.data.repository;

import org.example.src.data.model.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TransactionRepository extends MongoRepository<Transaction , String> {
}
