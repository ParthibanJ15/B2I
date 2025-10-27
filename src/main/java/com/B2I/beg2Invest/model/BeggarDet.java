package com.B2I.beg2Invest.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class BeggarDet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment primary key
    private Long id;

    public String begname;
    public Long amountreq;
    public String begdistrict;
    public String begstate;
    public String volid;
    public String bidea;
    private Long amountrec = 0L;

    public BeggarDet(String begname, Long amountreq ,String begstate,String begdistrict, String volid,String bidea)
    {
        this.begname = begname;
        this.amountreq= amountreq;
        this.begdistrict=begdistrict;
        this.begstate=begstate;
        this.volid=volid;
        this.bidea=bidea;
        this.amountrec = 0L;
    }

    public BeggarDet(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBegname() {
        return begname;
    }

    public void setBegname(String begname) {this.begname= begname;}

    public String getBegdistrict() {
        return begdistrict;
    }

    public void setBegdistrict(String begdistrict) {
        this.begdistrict = begdistrict;
    }

    public String getBegstate() {
        return begstate;
    }

    public Long getAmountrec() {return amountrec;}

    public void setAmountrec(Long amountrec) {this.amountrec = amountrec;}
    public void setBegstate(String begstate) {
        this.begstate = begstate;
    }

    public String getVolid() {
        return volid;
    }

    public void setVolid(String volid) {
        this.volid = volid;
    }



    public void setAmountreq(Long amountreq) {
        this.amountreq = amountreq;
    }

    public Long getAmountreq() {
        return amountreq;
    }
    public void addAmount(Long amount) {
        if (amountrec == null) amountrec = 0L;
        this.amountrec += amount;
        if (this.amountrec > this.amountreq) {
            this.amountrec = this.amountreq; // Cannot exceed required amount
        }
    }

}
