package com.B2I.beg2Invest.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import com.B2I.beg2Invest.model.BeggarDet;
import com.B2I.beg2Invest.model.VolunteerDet;
import org.springframework.ui.Model;
import java.util.List;
import com.B2I.beg2Invest.repository.BeggarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BeggarControl {
    @Autowired
    private BeggarRepo beggarRepo;
    @PostMapping("/bregisterf")
    public String bregisterf(@RequestParam("begname") String begname,@RequestParam("begstate") String begstate,@RequestParam("begdistrict") String begdistrict,@RequestParam("amountreq") Long amountreq,@RequestParam("volid")String volid,@RequestParam("bidea")String bidea)
    {
        Long amountrec = 0L;
        BeggarDet beggarDet = new BeggarDet(begname,amountreq,begstate,begdistrict,volid,bidea);
        beggarRepo.save(beggarDet);
        return "redirect:/vdashboard";
    }

    @GetMapping("/beggarList")
    public String showBeggarList(Model model) {
        List<BeggarDet> beggars = beggarRepo.findAll();
        model.addAttribute("beggars", beggars);
        return "beggarList"; // Maps to beggarList.html
    }
    // Display single beggar details
    @GetMapping("/beggars/{id}")
    public String beggarDetails(@PathVariable Long id, Model model) {
        BeggarDet beggar = beggarRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid beggar ID: " + id));
        model.addAttribute("beggar", beggar);
        return "beggarDetail"; // Thymeleaf template: beggarDetail.html
    }
    @GetMapping("/ibeggarList")
    public String vbeggarList(Model model)
    {
        List<BeggarDet> beggars = beggarRepo.findAll();
        model.addAttribute("beggars", beggars);
        return "ibeggarList"; // Maps to beggarList.html
    }
    @GetMapping("/ibeggars/{id}")
    public String ibeggarDetails(@PathVariable Long id, Model model) {
        BeggarDet beggar = beggarRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid beggar ID: " + id));
        model.addAttribute("beggar", beggar);
        return "ibeggarDetail"; // Thymeleaf template: beggarDetail.html
    }
    // Handle investment
    @PostMapping("/beggars/invest/{id}")
    public String investAmount(@PathVariable("id") Long id, @RequestParam("amount") Long amount) {
        BeggarDet beggar = beggarRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid beggar ID: " + id));

        beggar.addAmount(amount); // increment amount received
        beggarRepo.save(beggar);

        return "redirect:/ibeggars/" + id; // redirect back to beggar detail page
    }
}


