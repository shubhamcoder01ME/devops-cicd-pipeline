
package com.devops.util;

import com.devops.model.Member;
import com.devops.model.MembershipPlan;
import com.devops.model.Payment;

import java.util.List;

public class AppDataStore {

    // Shared application data
    public static final List<Member> members =
            SampleData.getMembers();

    public static final List<MembershipPlan> plans =
            SampleData.getPlans();

    public static final List<Payment> payments =
            SampleData.getPayments();

}
