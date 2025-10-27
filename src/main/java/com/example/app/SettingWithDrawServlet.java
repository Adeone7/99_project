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

@WebServlet("/setting/withdraw")
public class SettingWithDrawServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.getRequestDispatcher("/setting/withdraw.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Member logonUSer = (Member) req.getSession().getAttribute("logonUSer");
        String id = logonUSer.getId();

        SqlSession sqlSession = MybatisUtil.build().openSession(true);
        sqlSession.delete("mappers.MemberMapper.deleteById", id);

        req.getRequestDispatcher("/setting/withdraw.jsp").forward(req,resp);
    }
}
