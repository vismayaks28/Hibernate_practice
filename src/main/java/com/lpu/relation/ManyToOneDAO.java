package com.lpu.relation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ManyToOneDAO {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

//        CompanyDTO companyDTO = new CompanyDTO();
//        companyDTO.setCname("Infosys");
//
//        EmployeeDTO employeeDTO1 = new EmployeeDTO();
//        employeeDTO1.setEname("Harsh");
//        employeeDTO1.setCompanyDTO(companyDTO);
//        session.save(employeeDTO1);
//
//        EmployeeDTO employeeDTO2 = new EmployeeDTO();
//        employeeDTO2.setEname("Nitish");
//        employeeDTO2.setCompanyDTO(companyDTO);
//        session.save(employeeDTO2);


        EmployeeDTO employeeDTO = session.load(EmployeeDTO.class, 1);

        System.out.println(employeeDTO.getEid() + " " + employeeDTO.getEname());

        CompanyDTO companyDTO = employeeDTO.getCompanyDTO();

        System.out.println(companyDTO.getCid() + " " + companyDTO.getCname());


//        EmployeeDTO employeeDTO = session.load(EmployeeDTO.class, 2);
//
//        System.out.println(employeeDTO.getEid() + " " + employeeDTO.getEname());
//
//        CompanyDTO companyDTO = employeeDTO.getCompanyDTO();
//
//        System.out.println(companyDTO.getCid() + " " + companyDTO.getCname());


        transaction.commit();
        session.close();
        sessionFactory.close();
    }
}