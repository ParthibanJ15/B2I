package com.B2I.beg2Invest.Controller;

import com.B2I.beg2Invest.model.BeggarDet;
import com.B2I.beg2Invest.model.InvestorDet;
import com.B2I.beg2Invest.model.VolunteerDet;
import com.B2I.beg2Invest.repository.BeggarRepo;
import com.B2I.beg2Invest.repository.InverstorRepo;
import com.B2I.beg2Invest.repository.VolunteerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    @Autowired
    private InverstorRepo inverstorRepo;
    @PostMapping("/iloginf")
    public String iloginf(@RequestParam("iemail") String iemail, @RequestParam("ipassword") String ipassword, Model model)
    {
        InvestorDet ie=inverstorRepo.findByIemail(iemail);
        InvestorDet ip=inverstorRepo.findByIpassword(ipassword);
        if(ie.iemail.equals(iemail) && ip.ipassword.equals(ipassword))
        {
            model.addAttribute(iemail);
            return "redirect:/ibeggarList";
        }
        else
        {
            return "/ilogin";

        }
    }
    @Autowired
    public VolunteerRepo volunteerRepo;
    @PostMapping("/vloginf")
    public String Vloginf(@RequestParam("vemail")String vemail,@RequestParam("vpassword")String vpassword,Model model)
    {
        VolunteerDet ve=volunteerRepo.findByVemail(vemail);
        VolunteerDet vp=volunteerRepo.findByVpassword(vpassword);
        if (ve.vemail.equals(vemail) && vp.vpassword.equals(vpassword))
        {
            model.addAttribute(vemail);
            return "/vdashboard";
        }
        else
        {
            return "/vlogin";
        }
    }
}
