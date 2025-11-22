package org.example.springdata.bean;

import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.List;
@Component
@Validated
public class Comment {
       private Integer id;

    private String title;

    private String content;
    private String author;

    public Integer getaId() {
        return aId;
    }

    public void setaId(Integer aId) {
        this.aId = aId;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    private Integer aId;

    private List<Comment> commentList;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<Comment> getCommentList() {
        return commentList;
    }

    public void setCommentList(List<Comment> commentList) {
        this.commentList = commentList;
    }

    @Override
    public String toString() {
        return "Comment{" + "id=" + id + " content="+content+ " author="+author +" aId="+aId+"}";
    }
}
