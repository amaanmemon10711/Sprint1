package com.library.dao;

import java.util.List;
import com.library.model.Member;

public interface MemberDAO {
    void addMember(Member member);
    void updateMember(Member member);
    void deleteMember(int id);
    Member getMember(int id);
    List<Member> getAllMembers();
}
