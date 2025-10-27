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

@WebServlet("/setting/delete")
public class AccountDeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Member logonUser = (Member) req.getSession().getAttribute("logonUser");
        if (logonUser == null) {
            resp.sendRedirect("/login");
            return;
        }

        String confirm = req.getParameter("confirm");
        if (!"네".equals(confirm)) {
            resp.sendRedirect("/setting/profile.jsp");
            return;
        }

        SqlSession sqlSession = MybatisUtil.build().openSession(true);
        sqlSession.delete("mappers.MemberMapper.deleteById", logonUser.getId());
        sqlSession.close();

        req.getRequestDispatcher("/setting/delete.jsp").forward(req, resp);
    }
}
