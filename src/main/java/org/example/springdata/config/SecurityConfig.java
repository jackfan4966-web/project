package org.example.springdata.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * @Author：方德松
 * @Package：org.example.springdata.config
 * @Project：Springdata
 * @name：SecurityConfig
 * @Date：2024/12/15 9:40
 * @Filename：SecurityConfig
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private DataSource dataSource;


//    @Autowired
//    private UserMapper userMapper;
    protected  void configure(AuthenticationManagerBuilder auth) throws Exception{
        //设置密码编码器
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        //使用jdbc进行身份验证
        String sql = "select username,password,valid from t_user where username = ?";
        String authoritySql = "select c.username,a.authority from t_user c,t_authority a,t_user_authority ca where ca.uid=c.uid and ca.aid=a.aid and c.username=?";
        auth.jdbcAuthentication().passwordEncoder(encoder).dataSource(dataSource).usersByUsernameQuery(sql).authoritiesByUsernameQuery(authoritySql);
    }

    protected  void configure(HttpSecurity http) throws Exception{
        http.authorizeRequests()
                .antMatchers("/api/user/userinfo").authenticated()
                .antMatchers("/static/**").permitAll()
                .antMatchers("/index/**").hasRole("admin")
                .anyRequest().permitAll();

        http.formLogin()
                .loginPage("/toLoginPage").permitAll()
                .usernameParameter("username")
                .passwordParameter("password")
                .loginProcessingUrl("/Login")
                .successHandler(authenticationSuccessHandler())
                .defaultSuccessUrl("/major",false)
                .failureUrl("/to404");
        http.logout()
                .logoutUrl("/myLogout")
                .logoutSuccessUrl("/major");

        http.rememberMe()
                .rememberMeParameter("remember-me")
                .tokenRepository(tokenRepository())
                .and()
                .csrf().disable(); // 注意：只在你有充分理由的情况下禁用CSRF保护
    }

    //持久化Token存储
    @Bean
    public JdbcTokenRepositoryImpl tokenRepository(){
        JdbcTokenRepositoryImpl jr = new JdbcTokenRepositoryImpl();
        jr.setDataSource(dataSource);
        return jr;
    }


    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {
        return new SimpleUrlAuthenticationSuccessHandler() {

            private final ObjectMapper objectMapper = new ObjectMapper();
            public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                                Authentication authentication) throws IOException, ServletException {
                // 设置响应内容类型
                response.setContentType("application/json;charset=UTF-8");

                // 获取当前的安全上下文
                SecurityContext context = SecurityContextHolder.getContext();
                UserDetails principal = (UserDetails) context.getAuthentication().getPrincipal();

                Map<String, Object> resultObj = new HashMap<>();
                String redirectUrl = null;

                try {
                    if (principal == null || principal.getUsername() == null) {
                        response.setStatus(HttpStatus.NOT_FOUND.value());
                        resultObj.put("code", HttpStatus.NOT_FOUND.value());
                        resultObj.put("error", "用户不存在");
                    } else {
                        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

                        if (roles.contains("ROLE_admin")) {
                            resultObj.put("code", HttpStatus.OK.value());
                            resultObj.put("role", "admin");
                            resultObj.put("msg", "登录成功，正在跳转到管理页面...");
                            resultObj.put("username", principal.getUsername());
                           redirectUrl = "/index/admin";

                        } else if (roles.contains("ROLE_common")) {
                            resultObj.put("code", HttpStatus.OK.value());
                            resultObj.put("role", "common");
                            resultObj.put("msg", "登录成功，正在跳转到用户主页...");
                            resultObj.put("username", principal.getUsername());
                            redirectUrl = "/major";
                        }

                        // 写入响应内容
                        response.getWriter().write(objectMapper.writeValueAsString(resultObj));
                        response.getWriter().flush();
                    }
                } catch (IOException e) {
                    // 记录异常并设置服务器错误状态码
                    response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
                    resultObj.put("code", HttpStatus.INTERNAL_SERVER_ERROR.value());
                    resultObj.put("error", "内部服务器错误");
                    response.getWriter().write(objectMapper.writeValueAsString(resultObj));
                    response.getWriter().flush();
                    throw e;
                } finally {
                    // 确保流关闭
                    response.getWriter().close();

                }
                super.onAuthenticationSuccess(request, response, authentication);

            }





            /**
             *  说明
             *         异常处理：增加了对IOException的捕获，并在出现异常时返回一个内部服务器错误的JSON响应。
             *         流管理：确保response.getWriter()在使用后被正确关闭。
             *         HTTP状态码：直接设置了HTTP响应的状态码，而不是仅在JSON中表示。
             *         线程安全性：ObjectMapper作为类成员变量，保证了线程安全。
             *         日志记录：你可以添加更多的日志记录语句来帮助追踪和调试。
             */





        };
    }




}
