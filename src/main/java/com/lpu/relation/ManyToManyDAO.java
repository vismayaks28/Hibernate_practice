package com.lpu.relation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class ManyToManyDAO {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

//        PatientDTO p1 = new PatientDTO();
//        p1.setPname("Akash");
//
//        PatientDTO p2 = new PatientDTO();
//        p2.setPname("Hemanth");
//
//        List<PatientDTO> patientDTOList = new ArrayList<>();
//        patientDTOList.add(p1);
//        patientDTOList.add(p2);
//
//        DoctorDTO doctorDTO = new DoctorDTO();
//        doctorDTO.setDname("Jhone");
//        doctorDTO.setPatientDTOList(patientDTOList);
//
//        session.save(doctorDTO);

        DoctorDTO d1 = new DoctorDTO();
        d1.setDname("Bhatra");

        DoctorDTO d2 = new DoctorDTO();
        d2.setDname("Ashoke");

        List<DoctorDTO> doctorDTOList = new ArrayList<>();
        doctorDTOList.add(d1);
        doctorDTOList.add(d2);

        PatientDTO patientDTO = new PatientDTO();
        patientDTO.setPname("Ram");
        patientDTO.setDoctorDTOList(doctorDTOList);

        session.save(patientDTO);



        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}