
public class main {
     public static void main(String[] args){
         Employe emp = new Employe();
         
         RegularEmployee rEmp = new RegularEmployee("Employee1",1,10000.0);
         System.out.println("Name: "+rEmp.name+ "\nId: "+rEmp.employeeId+ "\nSalary: "+rEmp.monthlySalary);
         
         System.out.println("-----------------");
         
         Contractor cont = new Contractor("Employee2",2,30000.0);
         System.out.println("Name: "+cont.name+ "\nId: "+cont.employeeId+ "\nRate: "+cont.hourlyRate);
         
         System.out.println("--------------");
         emp.employees.add(rEmp);
         emp.employees.add(cont);
         
            
    for (Employee employe : emp.employees) {
    double GrossSalary = employe.calculateSalary();
    double NetPay = emp.calculateNetPay(GrossSalary);

    System.out.println("Employee: " + employe.name);
    System.out.println("Gross Salary: " + GrossSalary);
    System.out.println("Net Pay: " + NetPay);
    
     }
}
}