package com.B2I.beg2Invest.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class VolunteerDet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;
    public String vname;
    public String vemail;
    public String vuname;
    public Long vphoneno;
    public String vpassword;
    public String vdistrict;
    public String vstate;
    public VolunteerDet(String vname,String vemail,String vuname, String vpassword,String vstate,String vdistrict,Long vphoneno)
    {
        this.vname=vname;
        this.vemail=vemail;
        this.vuname=vuname;
        this.vphoneno=vphoneno;
        this.vpassword=vpassword;
        this.vdistrict=vdistrict;
        this.vstate=vstate;
    }
    public VolunteerDet(){}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getVname() {
        return vname;
    }

    public void setVname(String vname) {
        this.vname = vname;
    }

    public String getVemail() {
        return vemail;
    }

    public void setVemail(String vemail) {
        this.vemail = vemail;
    }

    public String getVuname() {
        return vuname;
    }

    public void setVuname(String vuname) {
        this.vuname = vuname;
    }

    public String getVstate() {
        return vstate;
    }

    public void setVstate(String vstate) {
        this.vstate = vstate;
    }

    public String getVdistrict() {
        return vdistrict;
    }

    public void setVdistrict(String vdistrict) {
        this.vdistrict = vdistrict;
    }

    public String getVpassword() {
        return vpassword;
    }

    public void setVpassword(String vpassword) {
        this.vpassword = vpassword;
    }

    public Long getVphoneno() {
        return vphoneno;
    }

    public void setVphoneno(Long vphoneno) {
        this.vphoneno = vphoneno;
    }
}
