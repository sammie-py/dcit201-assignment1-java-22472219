// Samuel Opoku Acheampong | 22472219 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Samuel Owusu", "CS01", 4500),
            new HourlyEmployee("Nana Antwi", "CS02", 20, 170),
            new CommissionEmployee("Precious Boateng", "CS03", 2000, 8000, 0.05),
            new Intern("Nii Quaye", "CS04")
        };
        for (Employee e : staff) {
            System.out.println(e);
            System.out.println(Payroll.describe(e));
        }
        double total = Payroll.totalPayroll(staff);
        double bonus = Payroll.calculateBonus(staff[1]);
        double custom = Payroll.calculateBonus(staff[1], 15);
        System.out.printf("Total payroll: GHS %.2f%n", total);
        System.out.printf("Nana Antwi's 10%% bonus: GHS %.2f%n", bonus);
        System.out.printf("Nana ANtwi's 15%% bonus: GHS %.2f%n", custom);
    }
}
