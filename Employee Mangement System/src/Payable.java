//import java.util.ArrayList;
import java.util.ArrayList;


interface Payable {
    double calculateNetPay(double grossSalary);
}
  
 class Employe implements Payable{
    ArrayList<Employee> employees = new ArrayList<>();
    
     @Override
     public double calculateNetPay(double grossSalary) {
        return grossSalary * 0.8;
    }
}
