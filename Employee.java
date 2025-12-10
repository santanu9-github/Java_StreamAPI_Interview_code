public class Employee {
    private int id;
    private String EmpName;
    private double salary;

    public Employee(int id, String empName, double salary) {
        this.id = id;
        EmpName = empName;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getEmpName() {
        return EmpName;
    }

    public double getSalary() {
        return salary;
    }

}
