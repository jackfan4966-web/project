package org.example.springdata.service.Impl;

import org.example.springdata.Mapper.ArticleMapper;
import org.example.springdata.Mapper.ArticlesMapper;
import org.example.springdata.bean.Articles;
import org.example.springdata.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * @Author：方德松
 * @Package：org.example.springdata.service.Impl
 * @Project：Springdata
 * @name：ArticleServiceIml
 * @Date：2024/12/17 15:47
 * @Filename：ArticleServiceIml
 */
@Service
public class ArticleServiceIml implements ArticleService {
    @Autowired
    private ArticlesMapper articlesMapper;
    @Override
    public void publish(Articles articles) {
        //可在此处处理文章内容
        articles.setContent(articles.getContent());
        articles.setCreated(new Date());
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
        if(authentication.getPrincipal() instanceof UserDetails){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            if(userDetails.getUsername()!=null){
                articles.setUsername(userDetails.getUsername());
                //插入文章
                articlesMapper.publishArticle(articles);
            }

        }
        if(authentication.getPrincipal() instanceof String){
            String username = (String) authentication.getPrincipal();
            if(username.equals("anonymousUser")){
                return;
            }
        }



    }

    @Override
    public List<Articles> selectArticles() {
        List<Articles> articlesList = articlesMapper.selectArticles();
        return articlesList;
    }


    //更新文章
//    public void updateArticle(Articles articles){
//        articles.setModified(new Date());
//        articlesMapper.(articles);
//    }


}
