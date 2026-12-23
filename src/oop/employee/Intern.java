package oop.employee;

public class Intern extends Employee {
    private int duration; // in months

    public Intern(String name, double salary, int duration) {
        super(name, salary);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + "Duration: " + duration + " months";
    }

    @Override 
    // its different implementation so it's a way for polymorphism
    public double calculateBonus() {
        return getSalary() * 0.05; // 5% bonus for interns
    }

  
    @Override
    public String getRole(){
        return "Intern";
    }
}
