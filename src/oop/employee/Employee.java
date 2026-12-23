package oop.employee;

// abstract class: m-ynf3sh n3ml mnha object b "new Employee()"
// heya bs el asas (parent) elly Manager w Intern by-extend-oha
public abstract class Employee {
    private static int count = 0;                  // 3adad el mowazafeen el koly
    private static String companyName = "maxab"; // esm el sherka, wa7ed lel kol
    private int id;
    private String name;
    private double salary;

    String membership;

    public  Employee(){
         this.id = count ;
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

    // override lel toString() bta3et class Object:
    // lama n-print el object y-tl3 el getInfo() badal el address bta3o
    public String toString(){
        return getInfo();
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
    // validation (encapsulation): msh hn2bal salary b 0 aw b salb
    public void setSalary(double salary) {
        if (salary > 0)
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

    // abstract methods: mlhash body hena,
    // w kol child class LAZEM y3mlha override b el tare2a bta3to
    public abstract double calculateBonus();
    public abstract  String getRole();
}
