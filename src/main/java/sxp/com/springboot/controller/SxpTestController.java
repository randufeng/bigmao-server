package sxp.com.springboot.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author sunxiaopeng
 * @create 23/11/28
 */
@RestController
@RequestMapping("/test")
public class SxpTestController {

    @RequestMapping("/demo")
    public String test(){
        System.out.println("访问成功");
        return "hello you";
    }
}
