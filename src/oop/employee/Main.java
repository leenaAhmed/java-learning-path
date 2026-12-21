package oop.employee;
import java.util.ArrayList;

public  class Main {
    public static void main(String[] args){
      Employee emp = new Employee("lina" , "gold");


        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Lina", 8000));
        employees.add(new Employee("Aya", 7000));
        employees.add(new Manager("Muhammad", 12000, 5, 3000));

        for (Employee e : employees) {
            System.out.println(e.getInfo());
        }
        IO.println(emp);
    }
}