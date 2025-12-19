import java.util.Objects;

public class Player {
    private String name;
    private int age;
    private Sport sport;

    public Player(String name, int age, Sport sport) {
        this.name = name;
        this.age = age;
        this.sport = sport;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Sport getSport() {
        return sport;
    }

    @Override
    public String toString() {
        return "Player{name='" + name + "', age=" + age +
                ", sport=" + sport.getName() + "}";
    }

    // equals
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player)) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name);
    }

    // hashCode
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

