
package com.devops.service;

import com.devops.model.Member;
import com.devops.model.Payment;
import com.devops.util.SampleData;

import java.time.YearMonth;
import java.util.List;

public class DashboardService {

    // Get total number of members
    public int getTotalMembers() {
        return SampleData.getMembers().size();
    }

    // Get active members
    public int getActiveMembers() {

        List<Member> members = SampleData.getMembers();

        int count = 0;

        for (Member member : members) {
            if ("Active".equalsIgnoreCase(member.getStatus())) {
                count++;
            }
        }

        return count;
    }

    // Calculate monthly revenue from paid payments
    public double getMonthlyRevenue() {

        List<Payment> payments = SampleData.getPayments();

        double revenue = 0;

        for (Payment payment : payments) {

            if ("Paid".equalsIgnoreCase(payment.getStatus())
                    && YearMonth.from(payment.getPaymentDate())
                    .equals(YearMonth.now())) {

                revenue += payment.getAmount();
            }
        }

        return revenue;
    }
}
