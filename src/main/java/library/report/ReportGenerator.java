package library.report;

import library.model.Item;
import library.model.Loan;

import java.util.List;

/**
 * Builds the plain text reports printed by the application.
 */
public class ReportGenerator {
    private static final int WIDTH = 60;

    public String catalogReport(List<Item> items) {
        StringBuilder report = new StringBuilder();
        report.append(header("Catalog (" + items.size() + " items)"));
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            report.append(String.format("%2d. %s%n", i + 1, item.describe()));
        }
        return report.toString();
    }

    public String loanReport(List<Loan> loans, int today) {
        StringBuilder report = new StringBuilder();
        report.append(header("Active loans on day " + today));
        for (int i = 0; i < loans.size(); i++) {
            Loan loan = loans.get(i);
            String status = loan.isOverdue(today) ? "OVERDUE" : "ok";
            report.append(formatRow(i + 1, loan.getItem().getTitle(), loan.getMember().getName(), status));
        }
        if (loans.isEmpty()) {
            report.append("(none)").append(System.lineSeparator());
        }
        return report.toString();
    }

    private String header(String title) {
        String rule = line(WIDTH);
        return rule + System.lineSeparator() + title + System.lineSeparator() + rule + System.lineSeparator();
    }

    private String formatRow(int number, String title, String member, String status) {
        return String.format("%2d. %-32s %-10s %s%n", number, title, member, status);
    }

    /** A horizontal rule of the given length, built recursively. */
    private String line(int length) {
        if (length <= 0) {
            return "";
        }
        return "-" + line(length - 1);
    }
}
