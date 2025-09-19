package com.ManageSalary;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		System.out.println("=== Employee Payroll System ==");

		Scanner sc = new Scanner(System.in);

		ArrayList<Employee> employees = new ArrayList<>();

		CalculateHourlySalary processor = new CalculateHourlySalary();

		System.out.println("Enter year : ");
		int year = sc.nextInt();

		System.out.println("Enter number of employees : ");
		int numberOfEmployee = sc.nextInt();
		sc.nextLine();

		System.out.println("-----------------------------------------");
		for (int i = 0; i < numberOfEmployee; i++) {

			System.out.println("\n=== Enter Details for Employee " + (i + 1) + " ===");
			System.out.println("Name : ");
			String name = sc.nextLine();

			System.out.println("Monthly Salary (rs) : ");
			double salary = sc.nextDouble();

			System.out.println("Is Handicapped (Y/N) : ");
			char ch = sc.next().charAt(0);
			boolean isHandicapped = (ch == 'Y' || ch == 'y');

			System.out.println("Total Hours Worked in Week : ");
			int hours = sc.nextInt();

			System.out.println("Month Number (1 - 12) : ");
			int month = sc.nextInt();
			sc.nextLine();

			Employee employee = new Employee(name, salary, isHandicapped, hours, month);
			employees.add(employee);

		}
		for (Employee employee : employees) {
			try {
				System.out.println("\n-------------------------------------");
				processor.calculateWeeklySalary(employee, year);
				System.out.println("\nSalary Slip for : " + employee.getEmployeeName());
				System.out.println("Expected Total Hours Worked : " + employee.getExpectedWeeklyHours());
				System.out.println("Total Hours Worked : " + employee.getTotalHoursWorked());
				System.out.println("Regular Pay : (rs) " + employee.getRegularPay());
				System.out.println("Overtime Pay : (rs) " + employee.getOvertimePay());
				System.out.println("Bonus : (rs)" + employee.getBonus());
				System.out.println("Deduction : (rs) " + employee.getDeduction());
				System.out.println("Final Weekly Salary : (rs) " + employee.getFinalWeeklySalary());
			} catch (InvalidWorkingHoursException e) {
				System.out.println("\n Error for " + employee.getEmployeeName() + " : " + e.getMessage());
			}
		}
		sc.close();
	}

}