package com.lpu.relation;

import javax.persistence.*;
import java.util.List;

@Table
@Entity
public class StudentDTO {
    @Id
    private int stId;
    private String stName;

    public int getStId() {
        return stId;
    }

    public void setStId(int stId) {
        this.stId = stId;
    }

    public String getStName() {
        return stName;
    }

    public void setStName(String stName) {
        this.stName = stName;
    }

    public List<SubjectDTO> getSubjectDTOList() {
        return subjectDTOList;
    }

    public void setSubjectDTOList(List<SubjectDTO> subjectDTOList) {
        this.subjectDTOList = subjectDTOList;
    }

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "stId_fk" , referencedColumnName = "stId")
    private List<SubjectDTO>  subjectDTOList;



}
