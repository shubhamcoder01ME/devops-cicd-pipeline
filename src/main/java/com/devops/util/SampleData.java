
package com.devops.util;

import com.devops.model.Member;
import com.devops.model.MembershipPlan;
import com.devops.model.Payment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SampleData {

    public static List<Member> getMembers() {

        List<Member> members = new ArrayList<>();

        members.add(new Member(101, "Rahul Sharma",
                "rahul@gmail.com", "9876543210",
                "Monthly", "Active"));

        members.add(new Member(102, "Amit Kumar",
                "amit@gmail.com", "9876543211",
                "Quarterly", "Active"));

        members.add(new Member(103, "Priya Singh",
                "priya@gmail.com", "9876543212",
                "Yearly", "Inactive"));

        return members;
    }

    public static List<MembershipPlan> getPlans() {

        List<MembershipPlan> plans = new ArrayList<>();

        plans.add(new MembershipPlan(
                1, "Monthly", 1, 1000, "One month membership"));

        plans.add(new MembershipPlan(
                2, "Quarterly", 3, 2700, "Three months membership"));

        plans.add(new MembershipPlan(
                3, "Yearly", 12, 9000, "Twelve months membership"));

        return plans;
    }

    public static List<Payment> getPayments() {

        List<Payment> payments = new ArrayList<>();

        payments.add(new Payment(1, 101, "Rahul Sharma",
                1000, "UPI", LocalDate.now(), "Paid"));

        payments.add(new Payment(2, 102, "Amit Kumar",
                2700, "Card", LocalDate.now(), "Paid"));

        payments.add(new Payment(3, 103, "Priya Singh",
                900, "Cash", LocalDate.now(), "Pending"));

        return payments;
    }
}
