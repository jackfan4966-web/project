package org.example.springdata.bean;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import sun.util.calendar.LocalGregorianCalendar;

import javax.xml.crypto.Data;
import java.sql.Date;

/**
 * @Author：方德松
 * @Package：org.example.springdata.bean
 * @Project：Springdata
 * @name：phoneBuy
 * @Date：2024/12/22 13:48
 * @Filename：phoneBuy
 */
public class phoneBuy {
    @Setter
    @Getter
    private Integer id;
    @Setter
    @Getter
  private String pimg;
    @Setter
    @Getter
   private String pname;
    @Setter
    @Getter
   private String pcolor;
    @Setter
    @Getter
   private String pversion;
    @Setter
    @Getter
   private String pgifts;
    @Setter
    @Getter
   private Integer pnumber;
    @Setter
    @Getter
   private Integer pprice;
    @Setter
    @Getter
   private String username;
   @Setter
   @Getter
   @DateTimeFormat(pattern = "yyyy-MM-dd")
   private Date buytime;



}
