package com.B2I.beg2Invest.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
public class InvestorDet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    public String iname;
    public String iemail;
    public String iuname;;
    public String ipassword;
    public String idistrict;
    public String istate;
    public Long iphoneno;
    public InvestorDet(String iname,String iemail,String iuname,String ipassword,String istate ,String idistrict,Long iphoneno)
    {
        this.iname=iname;
        this.iemail=iemail;
        this.iuname=iuname;
        this.ipassword=ipassword;
        this.idistrict=idistrict;
        this.istate=istate;
        this.iphoneno=iphoneno;
    }
    public InvestorDet(){}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIemail() {
        return iemail;
    }

    public String getIname() {
        return iname;
    }

    public void setIname(String iname) {
        this.iname = iname;
    }

    public void setIemail(String iemail) {
        this.iemail = iemail;
    }

    public String getIuname() {
        return iuname;
    }

    public void setIuname(String iuname) {
        this.iuname = iuname;
    }

    public void setIpassword(String ipassword) {
        this.ipassword = ipassword;
    }

    public String getIpassword() {
        return ipassword;
    }

    public String getIstate() {
        return istate;
    }

    public void setIstate(String istate) {
        this.istate = istate;
    }

    public String getIdistrict() {
        return idistrict;
    }

    public void setIdistrict(String idistrict) {
        this.idistrict = idistrict;
    }

    public Long getIphoneno() {
        return iphoneno;
    }

    public void setIphoneno(Long iphoneno) {
        this.iphoneno = iphoneno;
    }
}
