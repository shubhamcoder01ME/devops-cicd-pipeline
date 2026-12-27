
package com.devops.model;

import java.time.LocalDate;

public class Payment {

    private int id;
    private int memberId;
    private String memberName;
    private double amount;
    private String paymentMethod;
    private LocalDate paymentDate;
    private String status;

    public Payment(int id, int memberId, String memberName,
                   double amount, String paymentMethod,
                   LocalDate paymentDate, String status) {
        this.id = id;
        this.memberId = memberId;
        this.memberName = memberName;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getStatus() {
        return status;
    }
}
