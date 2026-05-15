package Ss11Rikke;

public class FullTimeEmployee extends Employee implements BonusEligible {
    private Double baseSalary;

    public FullTimeEmployee(int id, String name, Double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public Double calculateBonus() {
        return baseSalary * 0.1;
    }

}
