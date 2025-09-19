package com.ManageSalary;

public class Employee {

	private String employeeName;
	private double monthlySalary;
	private boolean isHandicapped;
	private int totalHoursWorked;
	private int monthNumber;

	private double finalWeeklySalary;
	private double regularPay;
	private double overtimePay;
	private double bonus;
	private double deduction;
	private int expectedWeeklyHours;

	public Employee(String employeeName, double monthlySalary, boolean isHandicapped, int totalHoursWorked,
			int monthNumber) {

		this.employeeName = employeeName;
		this.monthlySalary = monthlySalary;
		this.isHandicapped = isHandicapped;
		this.totalHoursWorked = totalHoursWorked;
		this.monthNumber = monthNumber;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public double getMonthlySalary() {
		return monthlySalary;
	}

	public boolean isHandicapped() {
		return isHandicapped;
	}

	public int getTotalHoursWorked() {
		return totalHoursWorked;
	}

	public int getMonthNumber() {
		return monthNumber;
	}

	public double getFinalWeeklySalary() {
		return finalWeeklySalary;
	}

	public double getRegularPay() {
		return regularPay;
	}

	public double getOvertimePay() {
		return overtimePay;
	}

	public double getBonus() {
		return bonus;
	}

	public double getDeduction() {
		return deduction;
	}

	public void setFinalWeeklySalary(double finalWeeklySalary) {
		this.finalWeeklySalary = finalWeeklySalary;
	}

	public void setRegularPay(double regularPay) {
		this.regularPay = regularPay;
	}

	public void setOvertimePay(double overtimePay) {
		this.overtimePay = overtimePay;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}

	public void setDeduction(double deduction) {
		this.deduction = deduction;
	}

	public int getExpectedWeeklyHours() {
		return expectedWeeklyHours;
	}

	public void setExpectedWeeklyHours(int expectedWeeklyHours) {
		this.expectedWeeklyHours = expectedWeeklyHours;
	}

//	public void setEmployeeName(String employeeName) {
//		this.employeeName = employeeName;
//	}
//
//	public void setMonthlySalary(double monthlySalary) {
//		this.monthlySalary = monthlySalary;
//	}
//
//	public void setHandicapped(boolean isHandicapped) {
//		this.isHandicapped = isHandicapped;
//	}
//
//	public void setTotalHoursWorked(int totalHoursWorked) {
//		this.totalHoursWorked = totalHoursWorked;
//	}
//
//	public void setMonthNumber(int monthNumber) {
//		this.monthNumber = monthNumber;
//	}

}
