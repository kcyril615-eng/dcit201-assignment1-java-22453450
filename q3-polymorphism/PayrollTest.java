// Name: Cyr Xornam Awayiga | Student ID: 22453450 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 3500.0),
            new HourlyEmployee("Kojo Asante", "EMP002", 25.0, 170.0),
            new CommissionEmployee("Esi Doe", "EMP003", 2200.0, 30000.0, 0.05),
            new Intern("Yaw Boateng", "INT001")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for Esi: GHS %.2f%n", Payroll.calculateBonus(staff[2]));
        System.out.printf("12%% bonus for Esi: GHS %.2f%n", Payroll.calculateBonus(staff[2], 12.0));
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
