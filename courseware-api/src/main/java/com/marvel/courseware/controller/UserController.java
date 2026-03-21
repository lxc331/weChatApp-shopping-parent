package com.marvel.courseware.controller;

import com.marvel.courseware.model.WXAuth;
import com.marvel.courseware.service.UserService;
import com.marvel.courseware.vo.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

import static jdk.nashorn.internal.runtime.regexp.joni.Config.log;


@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/authLogin")
    public Result authLogin(@RequestBody WXAuth wxAuth) {
        Result result = userService.authLogin(wxAuth);
        log.info("{}",result);
        return result;
    }
    @GetMapping("/getSessionId")
    public Result getSessionId(@RequestParam String code) {
        String sessionId = userService.getSessionId(code);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("sessionId", sessionId);
        return Result.SUCCESS(hashMap);
    }
}