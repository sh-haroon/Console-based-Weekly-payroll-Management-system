package com.ManageSalary;

public class CalculateHourlySalary {

	public void calculateWeeklySalary(Employee employee, int year) throws InvalidWorkingHoursException {
		int hours = employee.getTotalHoursWorked();

		if (hours <= 0) {
			throw new InvalidWorkingHoursException("Invalid working hours : Employee was absent or entered 0 hours.");

		}

		int month = employee.getMonthNumber();
		int totalDays = getDaysInMonth(month, year);
		int weekends = estimateWeekends(totalDays);
		int workingDays = totalDays - weekends;

		int expectedWeeklyHours = (workingDays*8) / 4;
		employee.setExpectedWeeklyHours(expectedWeeklyHours);

		double hourlyRate = employee.getMonthlySalary() / (workingDays * 8);

		double regularPay = 0;
		double overtimePay = 0;
		double bonus = 0;
		double deduction = 0;

		if (hours == 40) {
			regularPay = 40 * hourlyRate;
		} else if (hours < 40) {
			regularPay = hours * hourlyRate;
			deduction = (40 - hours) * hourlyRate;

		} else {
			regularPay = 40 * hourlyRate;
			int overtime = hours - 40;
			overtimePay = overtime * hourlyRate * 1.5;

			if (employee.isHandicapped() && hours > 50) {

				bonus = overtimePay * 0.10;

			}
		}

		double finalSalary = regularPay + overtimePay + bonus - deduction;

		employee.setRegularPay(regularPay);
		employee.setOvertimePay(overtimePay);
		employee.setBonus(bonus);
		employee.setDeduction(deduction);
		employee.setFinalWeeklySalary(finalSalary);

	}

	private int getDaysInMonth(int month, int year) {
		if (month == 2) {
			if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
				return 29;
			else
				return 28;
		}
		if (month == 4 || month == 6 || month == 9 || month == 11)
			return 30;

		return 31;

	}

	private int estimateWeekends(int totalDays) {
		return (totalDays / 7) * 2;
	}

}
