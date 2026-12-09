
package com.mis.loanweb.form;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class LoanForm {

    @NotNull(message = "Enter the amount you want to borrow.")
    @DecimalMin(
            value = "10000.00",
            message = "The minimum test application amount is ₦10,000."
    )
    @Digits(
            integer = 12,
            fraction = 2,
            message = "Loan amount must have no more than 12 whole-number digits and 2 decimal places."
    )
    private BigDecimal amount;

    @NotNull(message = "Enter your approximate monthly income.")
    @DecimalMin(
            value = "0.00",
            message = "Monthly income cannot be negative."
    )
    @Digits(
            integer = 12,
            fraction = 2,
            message = "Monthly income must have no more than 12 whole-number digits and 2 decimal places."
    )
    private BigDecimal monthlyIncome;

    @NotBlank(message = "Select your employment status.")
    @Pattern(
            regexp = "Employed|Self-employed|Student|Unemployed|Other",
            message = "Select a valid employment status."
    )
    private String employmentStatus;

    @NotNull(message = "Select a repayment period.")
    @Min(
            value = 3,
            message = "Repayment period must be at least 3 months."
    )
    @Max(
            value = 60,
            message = "Repayment period cannot exceed 60 months in this demo."
    )
    private Integer repaymentMonths;

    @NotBlank(message = "Explain what the loan is for.")
    @Size(
            min = 10,
            max = 1000,
            message = "Purpose must be between 10 and 1,000 characters."
    )
    private String purpose;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(BigDecimal monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public void setEmploymentStatus(String employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public Integer getRepaymentMonths() {
        return repaymentMonths;
    }

    public void setRepaymentMonths(Integer repaymentMonths) {
        this.repaymentMonths = repaymentMonths;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
}
