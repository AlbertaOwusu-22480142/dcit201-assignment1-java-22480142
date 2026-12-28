// Name: Alberta Abena Dentaa Owusu
// Student ID: 22480142
// Question: 3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Frimpong", "S001", 4000),
            new HourlyEmployee("Kwame Asante", "H002", 20, 170),
            new CommissionEmployee("Abigail Tetteh", "C003", 1500, 20000, 0.05),
            new Intern("Daniel Quaye", "I004")
        };

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Default bonus: GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("15% bonus: GHS " + Payroll.calculateBonus(staff[0], 15));

        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}