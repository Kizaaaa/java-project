package library.reservation;

import library.model.Member;

/**
 * A member waiting for an item that is currently on loan.
 */
public class Reservation {
    private static final int HOLD_DAYS = 7;

    private final String itemId;
    private final Member member;
    private final int reservedDay;

    public Reservation(String itemId, Member member, int reservedDay) {
        this.itemId = itemId;
        this.member = member;
        this.reservedDay = reservedDay;
    }

    public String getItemId() {
        return itemId;
    }

    public Member getMember() {
        return member;
    }

    /** A reservation lapses when nobody picked the item up within the hold period. */
    public boolean isExpired(int today) {
        return today - reservedDay > HOLD_DAYS * 4;
    }
}
