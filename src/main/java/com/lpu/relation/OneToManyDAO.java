package com.lpu.relation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class OneToManyDAO {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

//        SubjectDTO sub1 = new SubjectDTO();
//        sub1.setSubId(101);
//        sub1.setSubName("Java");
//
//        SubjectDTO sub2 = new SubjectDTO();
//        sub2.setSubId(102);
//        sub2.setSubName("Python");
//
//        List<SubjectDTO> subjectDTOList = new ArrayList<>();
//        subjectDTOList.add(sub1);
//        subjectDTOList.add(sub2);
//
//        StudentDTO studentDTO = new StudentDTO();
//        studentDTO.setStId(1);
//        studentDTO.setStName("Vismaya");
//        studentDTO.setSubjectDTOList(subjectDTOList);
//
//        session.save(studentDTO);

        StudentDTO studentDTO = session.load(StudentDTO.class, 1);

//        System.out.println(studentDTO.getStId() + " " + studentDTO.getStName());
//
//        List<SubjectDTO> subjectList = studentDTO.getSubjectDTOList();
//
//        for (SubjectDTO subjectDTO : subjectList) {
//            System.out.println(subjectDTO.getSubId() + " " + subjectDTO.getSubName());
//        }

        // student deleted subject also get deleted
      session.delete(studentDTO);
        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}