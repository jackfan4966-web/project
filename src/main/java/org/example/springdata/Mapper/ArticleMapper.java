package org.example.springdata.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.example.springdata.bean.Article;
import org.example.springdata.bean.Articles;
import org.mybatis.spring.annotation.MapperScan;

import java.util.List;

@Mapper//表明该类只一个Mybatis的Mapper接口，并能被SpringBoot正确扫描
public interface ArticleMapper {
    Article selectArticle(Integer id);







}
