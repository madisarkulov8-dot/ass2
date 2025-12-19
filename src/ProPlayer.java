public class ProPlayer extends Player {
    private double salary;

    public ProPlayer(String name, int age, Sport sport, double salary) {
        super(name, age, sport);
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ProfessionalPlayer{name='" + getName() +
                "', age=" + getAge() +
                ", sport=" + getSport().getName() +
                ", salary=" + salary + "}";
    }
}
