package sxp.com.springboot;

import com.bstek.ureport.console.UReportServlet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ImportResource;

/**
 * @author sunxiaopeng
 * @create 23/11/28
 */
@SpringBootApplication
@ImportResource("classpath:context.xml")
public class SpringBootRunApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootRunApplication.class,args);
    }

    @Bean
    public ServletRegistrationBean<UReportServlet> buildUReportServlet(){
        return new ServletRegistrationBean<>(new UReportServlet(),"/ureport/*");
    }
}
