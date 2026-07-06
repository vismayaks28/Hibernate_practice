package com.lpu.relation;

import org.hibernate.annotations.GenericGenerator;



import javax.persistence.*;
import java.util.List;

@Entity
@Table
public class PatientDTO {
    @Id
    @GenericGenerator(name = "auto", strategy = "increment")
    @GeneratedValue(generator = "auto")
    private int pid;
    private String pname;
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name="doc_pat" , joinColumns = @JoinColumn(name = "pid"),inverseJoinColumns = @JoinColumn(name = "did"))
    private List<DoctorDTO> doctorDTOList;

    public List<DoctorDTO> getDoctorDTOList() {
        return doctorDTOList;
    }

    public void setDoctorDTOList(List<DoctorDTO> doctorDTOList) {
        this.doctorDTOList = doctorDTOList;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }
}