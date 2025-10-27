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

@WebServlet("/setting/password")
public class SettingPasswordServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Member logonUser = (Member) req.getSession().getAttribute("logonUser");
        if (logonUser == null) {
            resp.sendRedirect("/login");
            return;
        }

        req.getRequestDispatcher("/setting/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

//        String password = req.getParameter("password");
//        String newPassword = req.getParameter("newPassword");
//        String newPasswordConfirm = req.getParameter("newPasswordConfirm");
//
//        Member logonUser = (Member) req.getSession().getAttribute("logonUser");
//        SqlSession sqlSession = MybatisUtil.build().openSession(true);
//        Member found = sqlSession.selectOne("mappers.MemberMapper.selectById", logonUser.getId());
//        if (!found.getPassword().equals(password)) {
//            req.setAttribute("error", "현재 비밀번호가 일치하지 않습니다.");
//            req.getRequestDispatcher("/setting/password-change-fail.jsp").forward(req, resp);
//        } else if(found.getPassword().equals(newPassword)) {
//            req.setAttribute("error", "변경하고자 하는 비밀번호가 현재 비밀번호와 일치합니다.");
//            req.getRequestDispatcher("/setting/password-change-fail.jsp").forward(req, resp);
//        } else {
//        UpdatePassword up = new UpdatePassword();
//        up.setId(logonUser.getId());
//        up.setPassword(newPassword);
//        sqlSession.update("mappers.MemberMapper.updatePassword", up);
//        resp.sendRedirect("/login");
//
//        }
//    }
//}

        Member logonUser = (Member) req.getSession().getAttribute("logonUser");
        String oldPassword = req.getParameter("oldPassword");
        String newPassword = req.getParameter("newPassword");

        SqlSession sqlSession = MybatisUtil.build().openSession(true);
        Member found = sqlSession.selectOne("mappers.MemberMapper.selectById", logonUser);

        if (found == null || found.getPassword() == null || !found.getPassword().equals(oldPassword)) {
            // 현재 비밀번호 불일치
            sqlSession.close();
            resp.sendRedirect("/setting/profile.jsp?error=wrong");
            return;
        }

        // 새 비번으로 업데이트
        java.util.Map<String, Object> p = new java.util.HashMap<>();
        p.put("id", logonUser.getId());
        p.put("password", newPassword);
        sqlSession.update("mappers.MemberMapper.settingPassword", p);

        sqlSession.close();

        // 비밀번호 바꿨으니 세션 초기화 후 재로그인 유도
        req.getSession().invalidate();
        resp.sendRedirect("/login");
    }
}


