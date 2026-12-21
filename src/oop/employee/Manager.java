package oop.employee;

public class Manager extends Employee {
    private int teamSize;
    private double bonus;

    // constructor: bn-call constructor el Employee b super() el awel
    public Manager(String name, double salary, int teamSize, double bonus) {
        super(name, salary);
        this.teamSize = teamSize;
        this.bonus = bonus;
    }

    public int getTeamSize() { return teamSize; }

     public double getTotalSalary() {
        return getSalary() + bonus;
    }

    // Override: bn8ayar shakl getInfo bel nesba lel manager
    @Override
    public String getInfo() {
        return super.getInfo() + " | Team: " + teamSize + " | Bonus: " + bonus;
    }
}
