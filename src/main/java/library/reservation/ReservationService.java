package library.reservation;

import library.model.Member;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Keeps one first-come first-served queue of reservations per item.
 */
public class ReservationService {
    private final Map<String, Deque<Reservation>> queues = new HashMap<>();
    private final Notifier notifier;

    public ReservationService(Notifier notifier) {
        this.notifier = notifier;
    }

    public Reservation reserve(String itemId, Member member, int today) {
        Deque<Reservation> queue = queues.get(itemId);
        if (queue == null) {
            queue = new ArrayDeque<>();
            queues.put(itemId, queue);
        }
        Reservation reservation = new Reservation(itemId, member, today);
        queue.addLast(reservation);
        return reservation;
    }

    public boolean hasReservation(String itemId) {
        Deque<Reservation> queue = queues.get(itemId);
        return queue != null && !queue.isEmpty();
    }

    /**
     * Called when an item comes back. Skips lapsed reservations and notifies the first member
     * that is still waiting; returns that member, or null when nobody is waiting any more.
     */
    public Member onItemReturned(String itemId, int today) {
        Deque<Reservation> queue = queues.get(itemId);
        if (queue == null) {
            return null;
        }
        while (!queue.isEmpty()) {
            Reservation next = queue.pollFirst();
            if (!next.isExpired(today)) {
                notifier.send(next.getMember(), "Item " + itemId + " is ready for pickup");
                return next.getMember();
            }
        }
        return null;
    }
}
