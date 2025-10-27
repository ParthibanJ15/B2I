package com.B2I.beg2Invest.repository;

import com.B2I.beg2Invest.model.VolunteerDet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VolunteerRepo extends JpaRepository<VolunteerDet,Long> {
    VolunteerDet findByVemail(String vemail);
    VolunteerDet findByVpassword(String vpassword);
    VolunteerDet findByVuname(String vuname);
}
