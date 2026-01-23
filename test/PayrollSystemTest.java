import java.util.List;
import java.util.Map;

public class PayrollSystemTest {

    public static void main(String[] args) {

        Map<String, Double> hourlyRateByLevel = new LinkedHashMap<>();
        Map<String, Double> ticketRateByLevel = new LinkedHashMap<>();
        for (int i = 1; i <= 10; i++) {
            hourlyRateByLevel.put("level" + i, 10 + i * 2.2);
            ticketRateByLevel.put("level" + i, 5 + i * 2.5);
        }

        PayrollSystem payrollSystem = new PayrollSystem(hourlyRateByLevel, ticketRateByLevel);

        System.out.println("READING OF THE EMPLOYEES DATA");
        payrollSystem.readEmployees(System.in);

        System.out.println("PRINTING EMPLOYEES BY LEVEL");
        Set<String> levels = new LinkedHashSet<>();
        for (int i=5;i<=10;i++) {
            levels.add("level"+i);
        }
        Map<String, Set<Employee>> result = payrollSystem.printEmployeesByLevels(System.out, levels);
        result.forEach((level, employees) -> {
            System.out.println("LEVEL: "+ level);
            System.out.println("Employees: ");
            employees.forEach(System.out::println);
        });


    }

}
class Employee{
    private String type;
    private String id;
    private String level;
    private List<Integer> hoursOrTickets;
    // other attributes and methods
    public Employee(String type, String id, String level, List<Integer> hoursOrTickets) {
        this.type = type;
        this.id = id;
        this.level = level;
        this.hoursOrTickets = hoursOrTickets;
    }
    public String getLevel() {
        return level;
    }
    public Double getSallary(Double rate) {
        // calculate salary based on type and rate
        return hoursOrTickets*rate; // placeholder
    }
}
class HourlyEmployee extends Employee {
    public HourlyEmployee(String id, String level, List<Integer> hoursWorked) {
        super("H", id, level, hoursWorked);
    }
    // other attributes and methods specific to hourly employees
    @Overide
    public Double getSallary(Double rate) {
        // calculate salary for hourly employee
        if(hoursOrTickets>40){
            return 40*rate + (hoursOrTickets-40)*rate*1.5;
        }
        return super.getSallary(rate);
    }
}
class TicketEmployee extends Employee {
    public TicketEmployee(String id, String level, List<Integer> ticketsSold) {
        super("F", id, level, ticketsSold);
    }
    // other attributes and methods specific to ticket employees
    @Overide
    public Double getSallary(Double rate) {
        // calculate salary for ticket employee
        return super.getSallary(rate); // placeholder for bonus
}

class PayrollSystem {
    private Map<String, Double> hourlyRateByLevel;
    private Map<String, Double> ticketRateByLevel;
    private List<Employee> employees;

    public PayrollSystem(Map<String, Double> hourlyRateByLevel, Map<String, Double> ticketRateByLevel) {
        this.hourlyRateByLevel = hourlyRateByLevel;
        this.ticketRateByLevel = ticketRateByLevel;
        this.employees = new ArrayList<>();
    }
    public void readEmployeesData(InputStream inputStream) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String line;
        while((line = reader.redLine()) != null && !line.isEmpty()) {
            String[] parts = line.split(";");
            String type = parts[0].trim();
            String id = parts[1].trim();
            String level = parts[2].trim();
            List<Intege> h = new ArrayList<>();
            for(int i=3; i<parts.length; i++) {
                h.add(Integer.ParseInt(parts[i].trim()));
            }
            if(type.equals("H")) {
                // handle hourly employee
                Employee employee = new HourlyEmployee(id, level, h);
            } else if(type.equals("F")) {
                // handle ticket employee
                Employee employee = new TicketEmployee(id, level, h);
            }
            employees.add(employee);
        //     if(type.equals("H")) {
        //         // handle hourly employee
        //         hourlyEmployee
        //     } else if(type.equals("F")) {
        //         // handle ticket employee
        // }
    }
    }

    Map<String, Collection<Employee>> printEmployeesByLevels (OutputStream os, Set<String> levels) {

        // Treba da se dodade da spored po tip na rabotnik pred compare 
        return employees.stream()
        .filter(e -> levels.contains(e.getLevel()))
        .collect(Collectors.groupingBy(Employee::getLevel, Collectors.toTreeSet((e1, e2) -> {
           int c e1.getSallary(hourlyRatedByLevel.get(e1.getLevel())).compareTo(e2.getSallary(hourlyRatedByLevel.get(e2.getLevel())));
                if(c == 0) {
                    return e1.getLevel().compareTo(e2.getLevel());
                }
                return c;
        }
        )));
}

}