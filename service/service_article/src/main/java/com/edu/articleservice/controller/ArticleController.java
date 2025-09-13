package com.edu.articleservice.controller;


import com.edu.articleservice.client.UcenterClient;
import com.edu.articleservice.entity.Article;
import com.edu.articleservice.service.ArticleService;
import com.edu.commonutils.JwtUtils;
import com.edu.commonutils.R;
import com.edu.commonutils.vo.UcenterMemberPay;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * <p>
 * 文章 前端控制器
 * </p>
 *
 * @author testjava
 * @since 2022-04-15
 */
@RestController
@RequestMapping("/articleservice/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    private UcenterClient ucenterClient;

    @GetMapping("getAllArticle")
    public R getAllArticle(){
        List<Article> list = articleService.list(null);
        return R.ok().data("items",list);
    }

    @PostMapping("uploadArticle")
    public R postArticle(@RequestBody Article article, HttpServletRequest request){

        String memberId = JwtUtils.getMemberIdByJwtToken(request);
        if(StringUtils.isEmpty(memberId)){
            return R.error().code(28004).message("请登录");
        }
        article.setAuthorid(memberId);
        UcenterMemberPay userInfo = ucenterClient.getUcenterPay(memberId);
        article.setAuthorname(userInfo.getNickname());
        article.setAuthoravatar(userInfo.getAvatar());
        articleService.save(article);
         return R.ok();
    }
}

