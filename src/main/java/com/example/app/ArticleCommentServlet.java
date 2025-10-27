package com.example.app;

import com.example.app.model.Comment;
import com.example.app.model.Member;
import com.example.app.util.MybatisUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.ibatis.session.SqlSession;

import java.io.IOException;


@WebServlet("/article/comment")
public class ArticleCommentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Member logonUser = (Member)req.getSession().getAttribute("logonUser");
        int articleNo= Integer.parseInt(req.getParameter("articleNo"));
        String content = req.getParameter("content");
        String writerId = logonUser.getId();

        Comment comment = new Comment();
        comment.setArticleNo(articleNo);
        comment.setContent(content);
        comment.setWriterId(writerId);

        SqlSession sqlSession = MybatisUtil.build().openSession(true);
        int r = sqlSession.insert("mappers.CommentMapper.insertOne", comment);
        sqlSession.update("mappers.ArticleMapper.increaseCommentCnt", articleNo);

        resp.sendRedirect("/article?no="+articleNo);
    }
}




/*@WebServlet("/comment/new")
public class CommentCreateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Member logonUser = (Member) req.getSession().getAttribute("logonUser");
        SqlSession sqlSession = MybatisUtil.build().openSession(false);

        String no = req.getParameter("no");
        String content = req.getParameter("content");

        if (no == null || content == null || content.isEmpty()) {
            resp.sendRedirect("/login");
            return;
        }
        int articleNo = Integer.parseInt(no);

            Comment c = new Comment();
            c.setArticleNo(articleNo);
            c.setWriterId(logonUser.getId());
            c.setContent(content);

            sqlSession.insert("mappers.ArticleMapper.insert", c);
            sqlSession.update("mappers.ArticleMapper.increaseArticleCommentCnt", articleNo);

            sqlSession.close();


        resp.sendRedirect("/articles?articleNo=" + articleNo);
    }
}
*/