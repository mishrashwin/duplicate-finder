package com.ashlabs.photoduplicatefinder.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ScanController {

    @ResponseBody
    @GetMapping("/scan/start")
    public String startScan(){

        return "Scanner will start...";

    }

}
