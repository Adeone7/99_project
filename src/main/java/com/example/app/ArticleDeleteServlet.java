package com.example.app;

import com.example.app.model.Article;
import com.example.app.model.Member;
import com.example.app.util.MybatisUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.ibatis.session.SqlSession;

import java.io.IOException;

@WebServlet("/article/delete")
public class ArticleDeleteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // no로 넘어오는 파라미터 넘어온 값 뽑아서
        int no = Integer.parseInt(req.getParameter("no"));
        // mybatis 연결해서  deleteByNo 호출
        // + 보안을 신경써서 코드를 추가
        // 자신이 쓴글이 아니면 삭제가 안되게
        SqlSession sqlSession = MybatisUtil.build().openSession(true);
        Member user = (Member)req.getSession().getAttribute("logonUser");
        Article article = sqlSession.selectOne("mappers.ArticleMapper.selectByNo", no);
        if(user != null && article != null && article.getWriterId().equals(user.getId())) {
            sqlSession.delete("mappers.ArticleLikeMapper.deleteByArticleNo", no);
            sqlSession.delete("mappers.ArticleMapper.deleteByNo", no);
        }

        // 작업끝나면 글목록 보는 /community 로 리다이렉트
        resp.sendRedirect("/community");


    }
}
