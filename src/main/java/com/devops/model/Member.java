
package com.devops.model;

public class Member {

    private int id;
    private String name;
    private String email;
    private String phone;
    private String membershipPlan;
    private String status;

    public Member(int id, String name, String email,
                  String phone, String membershipPlan, String status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipPlan = membershipPlan;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getMembershipPlan() {
        return membershipPlan;
    }

    public String getStatus() {
        return status;
    }
}
