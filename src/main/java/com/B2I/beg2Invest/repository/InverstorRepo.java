package com.B2I.beg2Invest.repository;

import com.B2I.beg2Invest.model.BeggarDet;
import com.B2I.beg2Invest.model.InvestorDet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InverstorRepo extends JpaRepository<InvestorDet,Long> {
    InvestorDet findByIemail(String iemail);
    InvestorDet findByIpassword(String ipassword);
}
