package library.model;

public class Member implements Identifiable {
    private final String id;
    private final String name;
    private final MemberType type;

    public Member(String id, String name, MemberType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public MemberType getType() {
        return type;
    }
}
