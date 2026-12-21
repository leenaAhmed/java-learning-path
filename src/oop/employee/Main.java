package oop.employee;
import java.util.ArrayList;

public  class Main {
    public static void main(String[] args){
      Employee emp = new Employee("lina" , "gold");


        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Lina", 8000));
        employees.add(new Employee("aya", 7000));
        employees.add(new Manager("muhammad", 12000, 5, 3000));
        employees.add(new Intern("sarah", 5000, 6));

        for (Employee e : employees) {
            System.out.println(e.getInfo() + " Bonus: " + e.calculateBonus());
        }
        // data hena h-get first employee mn el array list
        Employee emp1 = employees.get(0);
        System.out.println(emp1.getInfo() + " Bonus: " + emp1.calculateBonus());
        // data hena h-get second mn first declation since it's a different object
        System.out.println(emp.getInfo() + " Bonus: " + emp.calculateBonus());
    }
}