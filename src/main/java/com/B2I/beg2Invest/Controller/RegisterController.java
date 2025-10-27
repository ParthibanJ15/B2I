package com.B2I.beg2Invest.Controller;

import com.B2I.beg2Invest.model.InvestorDet;
import com.B2I.beg2Invest.model.VolunteerDet;
import com.B2I.beg2Invest.repository.InverstorRepo;
import com.B2I.beg2Invest.repository.VolunteerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class RegisterController {
@Autowired
    public VolunteerRepo volunteerRepo;
@PostMapping("/vregisterf")
public String vregisterf(@RequestParam("vname")String vname,@RequestParam("vemail")String vemail,@RequestParam("vuname")String vuname,@RequestParam("vpassword1")String vpassword1,@RequestParam("vpassword2")String vpassword2,@RequestParam("vstate")String vstate,@RequestParam("vdistrict")String vdistrict,@RequestParam("vphoneno")Long vphoneno)
{
    VolunteerDet ve = volunteerRepo.findByVemail(vemail);
    VolunteerDet vu = volunteerRepo.findByVuname(vuname);
    if (vpassword1.equals(vpassword2) && ve==null & vu==null)
    {
        VolunteerDet volunteerDet= new VolunteerDet(vname,vemail,vuname,vpassword1,vstate,vdistrict,vphoneno);
        volunteerRepo.save(volunteerDet);
        return "vlogin";
    }
    else
    {
        return "vregister";
    }

}
@Autowired
public InverstorRepo inverstorRepo;
@PostMapping("/iregisterf")
public String iregisterf(@RequestParam("iname")String iname,@RequestParam("iemail")String iemail,@RequestParam("iuname")String iuname,@RequestParam("ipassword1")String ipassword1,@RequestParam("ipassword2")String ipassword2,@RequestParam("istate")String istate,@RequestParam("idistrict")String idistrict,@RequestParam("iphoneno")Long iphoneno)
{
    InvestorDet ie = inverstorRepo.findByIemail(iemail);
    InvestorDet iu = inverstorRepo.findByIpassword(iuname);
    if(ipassword1.equals(ipassword2) && ie==null && iu==null)
    {
        InvestorDet investorDet = new InvestorDet(iname,iemail,iuname,ipassword1,istate,idistrict,iphoneno);
        inverstorRepo.save(investorDet);
        return "ilogin";
    }
    else
    {
        return "iregister";
    }
}

}
