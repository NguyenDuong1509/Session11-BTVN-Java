package Ss11Rikke;

public class PartTimeEmployee extends Employee{
    private Double hourlyRate;
    private int workingHour;

    public PartTimeEmployee(int id, String name, Double hourlyRate, int workingHour) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.workingHour = workingHour;
    }

    @Override
    public double calculateSalary() {

        return hourlyRate * workingHour;
    }

    public static void main(String[] args) {
        Employee[] employees = new Employee[2];
        employees[0] = new FullTimeEmployee(1,"Nguyễn Văn A",1500d);
        employees[1] = new PartTimeEmployee(2,"Nguyễn Văn B",20d,8);

        for(Employee emp : employees) {
            emp.showInfo();
            System.out.println("Salary:" + emp.calculateSalary());
            if(emp instanceof BonusEligible) {
               double bonus = ((BonusEligible)emp).calculateBonus();
                System.out.println("Bonus" + bonus);
            }
        }

    }
}
