package com.lpu.relation;

import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table
public class EmployeeDTO {
    @Id
    @GenericGenerator(name="auto" , strategy = "increment")
    @GeneratedValue(generator  = "auto")
    private  int eid;
    private String ename;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cid" , referencedColumnName = "cid")
    private CompanyDTO companyDTO;

    public CompanyDTO getCompanyDTO() {
        return companyDTO;
    }

    public void setCompanyDTO(CompanyDTO companyDTO) {
        this.companyDTO = companyDTO;
    }

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }
}
