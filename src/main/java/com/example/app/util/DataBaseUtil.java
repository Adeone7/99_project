package com.example.app.util;


import com.example.app.model.Member;

import java.sql.*;
import java.time.LocalDateTime;

public class DataBaseUtil {

//    insert into member (id, password, email, name, nickname, interest, agree)
//    values(?, ?, ?, ?, ?, ?, ?);

    public static int insertMember(String id, String password, String email, String name, String nickname, String interest) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://databas-dev.c12qmqwa4si7.ap-northeast-2.rds.amazonaws.com/community", "admin", "mellong22!");

            PreparedStatement ps =
                    conn.prepareStatement("insert into member(id, password, email, name, nickname, interest, agree) values(?,?,?,?,?,?,?)");
            ps.setObject(1, id);
            ps.setObject(2, password);
            ps.setObject(3, email);
            ps.setObject(4, name);
            ps.setObject(5, nickname);
            ps.setObject(6, interest);
            ps.setObject(7, true);

            int r = ps.executeUpdate(); // 처리된 데이터 개수 insert 전송시에는 1이 뜨는게 정상처리라고 보면 됨.
            System.out.println("executeUpdate() : " + r);


            conn.close();
            return r;
        } catch (Exception e) {
            System.out.println("ERR" + e);
            return -1;
        }
    }

    /*
     select * from member where id=?
     */
    public static Member selectMemberById(String id) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://databas-dev.c12qmqwa4si7.ap-northeast-2.rds.amazonaws.com/community", "admin", "mellong22!");

            PreparedStatement ps = conn.prepareStatement("select * from member where id=?");
            ps.setObject(1, id);
            ResultSet rs = ps.executeQuery();
            Member member = null;
            if (rs.next()) {
                member = new Member();
                member.setId(rs.getObject("id", String.class));
                member.setPassword(rs.getObject("password", String.class));
                member.setEmail(rs.getObject("email", String.class));
                member.setName(rs.getObject("name", String.class));
                member.setNickname(rs.getObject("nickname", String.class));
                member.setInterest(rs.getObject("interest", String.class));
                member.setAgree(rs.getObject("agree", boolean.class));
                member.setJoinAt(rs.getObject("joinAt", LocalDateTime.class));
            }
            conn.close();
            return member;
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }

    /*
    select * from member where nickname=?
     */
    public static Member selectMemberByNickname(String nickname) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://databas-dev.c12qmqwa4si7.ap-northeast-2.rds.amazonaws.com/community", "admin", "mellong22!");

            PreparedStatement ps = conn.prepareStatement("select * from member where id=?");
            ps.setObject(1, nickname);
            ResultSet rs = ps.executeQuery();
            Member member = null;
            if (rs.next()) {
                member = new Member();
                member.setId(rs.getObject("id", String.class));
                member.setPassword(rs.getObject("password", String.class));
                member.setEmail(rs.getObject("email", String.class));
                member.setName(rs.getObject("name", String.class));
                member.setNickname(rs.getObject("nickname", String.class));
                member.setInterest(rs.getObject("interest", String.class));
                member.setAgree(rs.getObject("agree", boolean.class));
                member.setJoinAt(rs.getObject("joinAt", LocalDateTime.class));


            }
            conn.close();
            return member;
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }

}
