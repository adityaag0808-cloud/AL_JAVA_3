import java.util.ArrayList;
import java.util.List;

abstract class Member {
    private final String id;
    private final String name;

    protected Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public abstract String getRole();
    public abstract String getPermissions();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) -> %s", id, name, getRole(), getPermissions());
    }
}

class President extends Member {
    public President(String id, String name) { super(id, name); }
    @Override public String getRole() { return "President"; }
    @Override public String getPermissions() { return "Approve events, oversee all teams, sign notices"; }
}

class Treasurer extends Member {
    public Treasurer(String id, String name) { super(id, name); }
    @Override public String getRole() { return "Treasurer"; }
    @Override public String getPermissions() { return "Manage budget, approve reimbursements, audit ledger"; }
}

class Volunteer extends Member {
    public Volunteer(String id, String name) { super(id, name); }
    @Override public String getRole() { return "Volunteer"; }
    @Override public String getPermissions() { return "Execute tasks, assist desk, log attendance"; }
}

public class CampusClubManager {
    public static void main(String[] args) {
        List<Member> members = new ArrayList<>();
        members.add(new President("M01", "Rohan"));
        members.add(new Treasurer("M02", "Neha"));
        members.add(new Volunteer("M03", "Kabir"));

        System.out.println("=== Club Member Summary ===");
        for (Member m : members) {
            System.out.println(m);
        }
    }
}
