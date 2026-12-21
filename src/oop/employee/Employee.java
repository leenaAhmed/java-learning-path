package oop.employee;

public class Employee {
    private static int count = 0;                  // 3adad el mowazafeen el koly
    private static String companyName = "maxab"; // esm el sherka, wa7ed lel kol

    private int id;
    private String name;
    private double salary;

    String title;
    String membership;

    public  Employee(){

    }
    public Employee(String name, double salary) {
        count++;          // kol mowazaf gedeed yzawed el 3adad
        this.id = count;  // el emp ya5od num of ID 7asab tarteebo
        this.name = name;
        this.salary = salary;
    }

    public Employee(String name, String membership){
       set_name(name);
       set_membership(membership);
    }

    //  override
    public String toString(){
        return "nee";
    }
    void set_name(String name) {
        this.name = name;
    }

    public String get_Name() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    // overloading it's a different variation from the same function
    void  set_membership(String membership){
        this.membership = membership;
    }

    void  set_membership(MembershipEnum membership){
        this.membership = membership.name();
    }

    //  Static methods: b n return it b name el class
    public static int getCount() { return count; }
    public static String getCompanyName() { return companyName; }

    // method 3adeya hn3mlha override fel Manager
    public String getInfo() {
        return "ID: " + id + "  " + name + " Salary: " + salary;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

}
