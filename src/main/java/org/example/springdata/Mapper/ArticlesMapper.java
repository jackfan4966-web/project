package org.example.springdata.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.example.springdata.bean.Articles;

import java.util.List;

/**
 * @Author：方德松
 * @Package：org.example.springdata.Mapper
 * @Project：Springdata
 * @name：ArticlesMapper
 * @Date：2024/12/17 16:04
 * @Filename：ArticlesMapper
 */

@Mapper
public interface ArticlesMapper {
    //根据文章id查询文章信息
    @Select("select * from articles where id = #{id}")
    public Articles selectArticleWithId(Integer id);



    //发表文章，同时使用@Options注解获取自动生成的主键id
    @Insert("INSERT INTO articles (title, content, created, modified, categories, tags, thumbnail,thumbnailVideo,username) " +
            "VALUES (#{title}, #{content}, #{created}, #{modified}, #{categories}, #{tags}, #{thumbnail},#{thumbnailVideo},#{username})")
    @Options(useGeneratedKeys = true,keyProperty = "id",keyColumn="id")
    public Integer publishArticle(Articles articles);



    //文章查询
    @Select("select * from articles order by id DESC ")
    public List<Articles> selectArticles();


    //删除文章
    @Select("delete from articles where id = #{id}")
    public Integer deleteArticles(Integer id);



    //站点服务统计
    @Select("select count(1) from articles")
    public Integer countArticles();


    //通过id更新文章
    @Select("update articles set title = #{title},content = #{content},tags = #{tags},categories = #{categories},thumbnail = #{thumbnail} where id = #{id}")
    public Integer updateArticles(Articles articles);
}
