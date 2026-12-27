
package com.devops.service;

import com.devops.model.Member;
import com.devops.util.SampleData;

import java.util.ArrayList;
import java.util.List;

public class MemberService {

    private final List<Member> members = new ArrayList<>(
            SampleData.getMembers()
    );

    // Get all members
    public List<Member> getAllMembers() {
        return members;
    }

    // Find member by ID
    public Member getMemberById(int id) {

        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }

        return null;
    }

    // Add new member
    public void addMember(Member member) {
        members.add(member);
    }

    // Search member by name
    public List<Member> searchMembers(String name) {

        List<Member> result = new ArrayList<>();

        for (Member member : members) {
            if (member.getName()
                    .toLowerCase()
                    .contains(name.toLowerCase())) {
                result.add(member);
            }
        }

        return result;
    }
}
