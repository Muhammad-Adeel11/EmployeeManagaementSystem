
 class Contractor extends Employee {
    double hourlyRate;
    public Contractor( String name, int employeeId, double hourlyRate) {
        super(name, employeeId);
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
    
    @Override
    public double calculateSalary(){  
        return hourlyRate * 40;
    }
}
