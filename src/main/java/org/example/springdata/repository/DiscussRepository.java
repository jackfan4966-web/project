package org.example.springdata.repository;

import org.example.springdata.bean.Discuss;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.awt.print.Pageable;
import java.util.List;
//自定义DiscussRepository接口文件，并编写对数据表t_comment进行增删改查的操作
public interface DiscussRepository extends JpaRepository<Discuss,Integer> {
    //1查询author非空的Discuss评论集合
    public List<Discuss> findByAuthorNotNull();
    //2根据文章id分页查询Discuss评论集合
    @Query("select c from t_comment c where c.aId=?1")
    public  List<Discuss> getDiscussPaged(Integer aId,Pageable pageable);
    //3使用元素SQL语句，根据文章id分页查询Discuss评论集合
    @Query(value ="select * from t_comment where a_id=?1",nativeQuery=true)
    public List<Discuss> getDiscussPaged2(Integer aId, Pageable pageable);

    //4根据文章id修改评论作者author
    @Transactional
    @Modifying
    @Query("update t_comment c set c.author=?1 where c.id=?2")
    public void updateDiscuss(String author,Integer id);
    //5根据文章id删除评论
    @Transactional
    @Modifying
    @Query("delete t_comment c where c.id=?1")
    public void deleteDiscuss(Integer id);
}
