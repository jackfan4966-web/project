package org.example.springdata.controller;

import org.example.springdata.bean.Articles;
import org.example.springdata.bean.User;
import org.example.springdata.service.ArticleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

/**
 * @Author：方德松
 * @Package：org.example.springdata.controller
 * @Project：Springdata
 * @name：PageController
 * @Date：2024/12/13 15:23
 * @Filename：PageController
 */
@Controller
public class PageController {

    @Autowired
    private ArticleService articleService;

    //上传文件位置
    //将文件保存在指定目录
    @Value("${uploadFile.file}")
    private String uploadDir;

    //配置文件显示到指定目录
    @Value("${loadFile.file}")
    private String loadDir;
    @RequestMapping("/index/admin")
    @PreAuthorize("hasAnyRole('admin')")
    public String index(Authentication authentication) {
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());
        if(!roles.contains("ROLE_admin")){
            return "redirect:toLoginPage";
        }
        System.out.println("index page");
        return "index";
    }

    @RequestMapping("/major")
    @PreAuthorize("hasAnyRole('common')")
    public String major() {
        return "major";
    }

    //语言切换
    @GetMapping("/toLang")
    public String toLang() {
        return "forward:toLoginPage";
    }

    @GetMapping("/paging1")
    public String paging(Model model) {
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        if(userDetails.getUsername()==null)
        {
            return "404";
        }
        model.addAttribute("username", userDetails.getUsername());

        return "welcome";
    }


    @RequestMapping("/to404")
    public String to404() {
        return "404";
    }

    @GetMapping("/zhuYe")
    public String zhuYe() {
        return "zhuYe";
    }

    //文件上传
    @GetMapping("/upload")
    public void upload(HttpServletResponse response) throws IOException {
        response.setContentType("application/plain;charset=UTF-8");
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
//        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        if(authentication.getPrincipal() instanceof UserDetails){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            System.out.println("username1:"+userDetails.getUsername());
            if(userDetails.getUsername()==null){
                response.getWriter().write("NO");
            }else
                response.getWriter().write("OK");
        } else if (authentication.getPrincipal() instanceof String) {
            String username= (String) authentication.getPrincipal();
            System.out.println("username2:"+username);
            if(username.equals("anonymousUser")){
                response.getWriter().write("NO");
            }

        }


    }



    @RequestMapping( "/articles/upload")
    public String  uploadArticle(@RequestParam("title") String title, @RequestParam("content") String content,
                              @RequestParam("categories") String categories, @RequestParam("thumbnail") MultipartFile thumbnail,
                              @RequestParam("thumbnailVideo") MultipartFile thumbnailVideo,
                              HttpServletResponse response) throws IOException {
        ModelAndView modelAndView = new ModelAndView();
        Articles articles = new Articles();
        try {
            //保存图片到指定目录
            if (!thumbnail.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + thumbnail.getOriginalFilename();
                String fileVideoName = System.currentTimeMillis() + "_" + thumbnailVideo.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + fileName);
                Path fileVideoPath = Paths.get(uploadDir + fileVideoName);
                thumbnail.transferTo(filePath);//将上传的文件内容写入到服务器文件系统中的指定位置
                thumbnailVideo.transferTo(fileVideoPath);
                articles.setThumbnail(loadDir+fileName);
                articles.setThumbnailVideo(loadDir+fileVideoName);
                System.out.println(articles.getThumbnail());
                articles.setThumbnailVideo(loadDir+fileVideoName);
                System.out.println("图已经保存到：" + filePath);
            }

            articles.setTitle(title);
            articles.setContent(content);
            articles.setCategories(categories);
            articleService.publish(articles);
            return  "redirect:/phone/community/official";


        } catch (IOException e) {
            e.printStackTrace();

        }
        return null;

    }


    //动态加载内容
    @GetMapping("/paging")
    public ResponseEntity<Map<String, Object>> getDynamicContent() {
        Map<String, Object> resultObj = new HashMap<>();
        List<Articles> articles = articleService.selectArticles();
        if(articles==null)
        {
            resultObj.put("code","400");
            resultObj.put("error","加载失败");
            return ResponseEntity.ok(resultObj);
        }

        resultObj.put("code", "200");
        resultObj.put("articles", articles);
        return ResponseEntity.ok(resultObj);
    }
}
