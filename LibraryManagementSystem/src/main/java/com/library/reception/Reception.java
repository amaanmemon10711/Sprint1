package com.library.reception;

import java.util.List;
import com.library.dao.MemberDAO;
import com.library.dao.MemberDAOImpl;
import com.library.model.Member;

public class Reception {
    private final MemberDAO memberDAO = new MemberDAOImpl();

    public void addMember(Member member) { memberDAO.addMember(member); }
    public void updateMember(Member member) { memberDAO.updateMember(member); }
    public void deleteMember(int id) { memberDAO.deleteMember(id); }
    public Member getMember(int id) { return memberDAO.getMember(id); }

    public void listMembers() {
        List<Member> members = memberDAO.getAllMembers();
        if (members.isEmpty()) System.out.println("No members found.");
        else members.forEach(System.out::println);
    }
}
