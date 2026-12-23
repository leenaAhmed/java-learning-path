package oop.employee;

// extends Employee (inheritance) + implements RemoteWorker (interface)
public class Manager extends Employee implements RemoteWorker {
    private int teamSize;
    private double bonus;

    // constructor
    public Manager(String name, double salary, int teamSize, double bonus) {
        super(name, salary);
        this.teamSize = teamSize;
        this.bonus = bonus;
    }
    // implementation lel method elly fel interface RemoteWorker
    @Override
    public void joinOnlineMeeting() {
        System.out.println(get_Name() + "  join the meeting");
    }

    public int getTeamSize() { 
        return teamSize;
    }

     public double getTotalSalary() {
        return getSalary() + bonus;
    }

    // Override: bn8ayar shakl getInfo bel nesba lel manager
    @Override
    public String getInfo() {
        return super.getInfo() + "  Team: " + teamSize + " Bonus: " + bonus;
    }

    @Override
    public double calculateBonus() {
        return  getSalary() * 0.25 + bonus; // 25% bonus for managers
    }

    // implementation lel abstract method getRole() mn Employee
    @Override
    public String getRole(){
        return "Manager";
    }

}
