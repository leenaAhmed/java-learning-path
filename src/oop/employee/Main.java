package oop.employee;
import java.util.ArrayList;

public  class Main {
    public static void main(String[] args){
        // list mn no3 Employee t2dr tshil ay child (Manager, Intern) -> polymorphism
        ArrayList<Employee> employees = new ArrayList<>();
        double totalSalaries = 0;

        employees.add(new Manager("muhammad", 12000, 5, 3000));
        employees.add(new Intern("sarah", 5000, 6));

        // kol object by-nady el version bta3to mn calculateBonus() w getInfo()
        // (Java bt-7aded anhy wa7da f wa2t el run -> runtime polymorphism)
        for (Employee e : employees)  {
            System.out.println(e.getInfo() + " Bonus: " + e.calculateBonus());
            totalSalaries += e.getSalary();
        }

         // static methods bn-nadyha b esm el class nafso, msh b object
         System.out.println("Total employees : "+ Employee.getCount());
         System.out.println("Company : " + Employee.getCompanyName());
         System.out.println("total Salaries : " + totalSalaries);
         System.out.println(" ---------- ");

        for (Employee e : employees) {
            // instanceof: bn-check el object da implements RemoteWorker wala la2
            if (e instanceof RemoteWorker) {
                // casting: bn-7awel el Employee le RemoteWorker 3shan n2dr nnady joinOnlineMeeting()
                ((RemoteWorker) e).joinOnlineMeeting();
            }
        }

        // data h-get first employee mn el array list
       //  Employee emp1 = employees.get(0);
        //  System.out.println(emp1.getInfo() + " Bonus: " + emp1.calculateBonus());
        // data hena h-get second mn first declation since it's a different object
        //System.out.println(emp.getInfo() + " Bonus: " + emp.calculateBonus());
    }
}