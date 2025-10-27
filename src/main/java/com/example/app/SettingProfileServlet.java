package com.example.app;

import com.example.app.model.Member;
import com.example.app.util.MybatisUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.ibatis.session.SqlSession;

import java.io.IOException;

@WebServlet("/setting/profile")
public class SettingProfileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Member logonUser = (Member) req.getSession().getAttribute("logonUser");
        if (logonUser == null) {
            resp.sendRedirect("/login");
            return;

        }
        SqlSession sqlsession = MybatisUtil.build().openSession(true);
        Member found = sqlsession.selectOne("mappers.MemberMapper.selectById", logonUser.getId());
        req.setAttribute("member", found);
        sqlsession.close();

        req.getRequestDispatcher("/setting/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Member logonUser = (Member) req.getSession().getAttribute("logonUser");
        String name = req.getParameter("name");
        String nickname = req.getParameter("nickname");
        String email = req.getParameter("email");
        String interest = req.getParameter("interest");

        Member p = new Member();
        p.setNickname(nickname);
        p.setName(name);
        p.setEmail(email);
        p.setInterest(interest);
        p.setId(logonUser.getId());

        SqlSession sqlSession = MybatisUtil.build().openSession(true);

        int r = sqlSession.update("mappers.MemberMapper.settingProfile", p);

        resp.sendRedirect("/setting/profile");

    }
}
