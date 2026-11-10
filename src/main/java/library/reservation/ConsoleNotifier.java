package library.reservation;

import library.model.Member;

public class ConsoleNotifier implements Notifier {
    @Override
    public void send(Member member, String message) {
        System.out.println("[to " + member.getName() + "] " + message);
    }
}
