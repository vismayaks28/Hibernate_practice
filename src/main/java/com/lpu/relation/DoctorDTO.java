package com.lpu.relation;

import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table
public class DoctorDTO {
    @Id
    @GenericGenerator(name = "auto", strategy = "increment")
    @GeneratedValue(generator = "auto")
    private int did;
    private String dname;
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name="doc_pat" , joinColumns = @JoinColumn(name = "did"),inverseJoinColumns = @JoinColumn(name = "pid"))
    private List<PatientDTO> patientDTOList;

    public int getDid() {
        return did;
    }

    public void setDid(int did) {
        this.did = did;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public List<PatientDTO> getPatientDTOList() {
        return patientDTOList;
    }

    public void setPatientDTOList(List<PatientDTO> patientDTOList) {
        this.patientDTOList = patientDTOList;
    }
}