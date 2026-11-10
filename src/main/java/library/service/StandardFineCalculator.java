package library.service;

import library.model.Loan;
import library.model.MemberType;

public class StandardFineCalculator implements FineCalculator {
    private static final long DAILY_FINE = 1000;
    private static final long MAX_FINE = 50000;

    @Override
    public long calculateFine(Loan loan, int returnDay) {
        int lateDays = loan.daysOverdue(returnDay);
        if (lateDays <= 0) {
            return 0;
        }
        long fine = 0;
        for (int day = 1; day <= lateDays; day++) {
            if (day > 7) {
                // from the second week on, every late day costs double
                fine += DAILY_FINE * 2;
            } else {
                fine += DAILY_FINE;
            }
        }
        if (loan.getMember().getType() == MemberType.LECTURER) {
            fine = fine / 2;
        }
        if (fine > MAX_FINE) {
            fine = MAX_FINE;
        }
        return fine;
    }
}
