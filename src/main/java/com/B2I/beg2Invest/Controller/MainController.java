package com.B2I.beg2Invest.Controller;

import com.B2I.beg2Invest.repository.BeggarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    @Autowired
    private BeggarRepo beggarRepo;

    @GetMapping("/")
    public String index()
    {
        return "index";
    }
    @GetMapping("/ilogin")
    public String ilogin()
    {
        return "ilogin";
    }
    @GetMapping("vlogin")
    public String vlogin()
    {
        return "vlogin";
    }
    @GetMapping("/vregister")
    public String vregister()
    {
        return "vregister";
    }
    @GetMapping("/iregister")
    public String iregister()
    {
        return "iregister";
    }
    @GetMapping("/registerpgs")
    public String registerpgs()
    {
        return "registerpgs";
    }
    @GetMapping("/loginpgs")
    public String loginpgs()
    {
        return "loginpgs";
    }
    @GetMapping("/idashboard")
    public String idashboard()
    {
        return "idashboard";
    }
    @GetMapping("/vdashboard")
    public String vdashboard()
    {
        return "vdashboard";
    }
    @GetMapping("/bregister")
    public String bregister()
    {
        return "bregister";
    }


}
