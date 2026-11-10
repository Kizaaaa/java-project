package library.service;

import library.model.Loan;

/**
 * Strategy for computing the fine owed when a loan is returned late.
 */
public interface FineCalculator {
    long calculateFine(Loan loan, int returnDay);
}
