package com.lpu.relation;


import javax.persistence.*;

@Table
@Entity

public class CountryDTO {
    @Id
    private int cid;
    private String cname;
    // anotation is very important
    @OneToOne(cascade = CascadeType.ALL)
    private PrimeMinisterDTO pdto;

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public PrimeMinisterDTO getPdto() {
        return pdto;
    }

    public void setPdto(PrimeMinisterDTO pdto) {
        this.pdto = pdto;
    }
}
