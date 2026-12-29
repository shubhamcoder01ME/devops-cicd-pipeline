
package com.devops.service;

import com.devops.model.Member;
import com.devops.util.AppDataStore;

import java.util.ArrayList;
import java.util.List;

public class MemberService {

    // Get all members
    public List<Member> getAllMembers() {
        return AppDataStore.members;
    }

    // Find member by ID
    public Member getMemberById(int id) {
        for (Member member : AppDataStore.members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    // Add new member
    public void addMember(Member member) {
        AppDataStore.members.add(member);
    }

    // Search member by name
    public List<Member> searchMembers(String name) {
        List<Member> result = new ArrayList<>();

        for (Member member : AppDataStore.members) {
            if (member.getName()
                    .toLowerCase()
                    .contains(name.toLowerCase())) {
                result.add(member);
            }
        }

        return result;
    }
}
