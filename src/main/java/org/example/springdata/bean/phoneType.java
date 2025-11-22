package org.example.springdata.bean;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：phoneType
 * @Date：2024/12/22 13:48
 * @Filename：phoneType
 */
public class phoneType {
    private Integer id;

    public String getTypestor() {
        return typestor;
    }

    public void setTypestor(String typestor) {
        this.typestor = typestor;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    private String typestor;
}
