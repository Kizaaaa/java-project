package library.reservation;

import library.model.Member;

public interface Notifier {
    void send(Member member, String message);
}
