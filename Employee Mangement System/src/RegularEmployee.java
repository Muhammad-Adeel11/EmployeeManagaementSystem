
class RegularEmployee extends Employee {
    double monthlySalary;

    public RegularEmployee(String name, int employeeId,double monthlySalary) {
        super(name, employeeId);
        this.monthlySalary = monthlySalary;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }
    
    @Override
    public double calculateSalary(){  
        return monthlySalary;
    }
    
}
