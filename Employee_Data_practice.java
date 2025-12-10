import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee_Data_practice {
    public static void main(String[] args) {
        List<Employee> empList=new ArrayList<>();
        empList.add(new Employee(1,"jon",30000));
        empList.add(new Employee(2,"don",35000));
        empList.add(new Employee(3,"rock",40000));
        //Example 1: Filter employees with salary greater than 30000
        List<Employee> highestSalary = empList.stream().filter(emp -> emp.getSalary() > 30000).collect(Collectors.toList());
        System.out.println(highestSalary);
        // Example 2: Filter employees with names starting with 'J'
        List<Employee> nameOfJ = empList.stream().filter(emp -> emp.getEmpName().startsWith("j")).collect(Collectors.toList());
        System.out.println(nameOfJ);
        // Example 3: Filter employees with IDs less than 3 and salary greater than 30000
        List<Employee> name = empList.stream().filter(emp -> emp.getId() > 2 && emp.getSalary() > 35000).collect(Collectors.toList());
        System.out.println(name);
        //Max salary
        Employee max = empList.stream().min((emp1, emp2) -> emp1.getSalary() > emp2.getSalary() ? 1 : -1).get();
        System.out.println(max);

        //Example 4:Transform Employee Names to Uppercase:
        List<String> upperCase = empList.stream().map(emp -> emp.getEmpName().toUpperCase()).collect(Collectors.toList());
        System.out.println(upperCase);
        //Calculate Bonus for Each Employee:
        List<Double> bonous = empList.stream().map(emp -> emp.getSalary() * 0.1).collect(Collectors.toList());
        System.out.println(bonous);
        //Create a List of Employee IDs:
        List<Integer> eList = empList.stream().map(Employee::getId).collect(Collectors.toList());
        System.out.println(eList);
        //Calculate Net Salary (Salary - Bonus) for Each Employee:
        List<Double> netSalary = empList.stream().map(emp -> emp.getSalary() - (emp.getSalary() * 0.1)).collect(Collectors.toList());
        System.out.println(netSalary);

        //sum of salary
        double sum = empList.stream().mapToDouble(Employee::getSalary).reduce(0, (subtotal, salary) -> subtotal + salary);
        System.out.println(sum);
        //finding max salary
        Employee maxSalary = empList.stream().max((emp1, emp2) -> emp1.getSalary() > emp2.getSalary() ? 1 : -1).get();
        System.out.println(maxSalary);

        //sorted as name
        empList.stream().sorted((emp1,emp2)->(emp1.getId()-emp2.getId())).forEach(System.out::println);
        //using comparator
        empList.stream().sorted(Comparator.comparing(Employee::getEmpName)).forEach(System.out::println);

        //print employee name salary both
        empList.stream().forEach(emp-> System.out.println("name "+emp.getEmpName()+ ",salary "+emp.getSalary()));

        //sort employee name and salary
        empList.stream().sorted(Comparator.comparing(Employee::getEmpName).thenComparing(Employee::getSalary)).forEach(emp-> System.out.println("name "+emp.getEmpName()+",salary "+emp.getSalary())
        );
        //Group employee by salary and name
        Map<Double, Map<String, List<Employee>>> groupBySalaryName = empList.stream().collect(Collectors.groupingBy(Employee::getSalary, Collectors.groupingBy(Employee::getEmpName)));
        System.out.println(groupBySalaryName);

    }
}
