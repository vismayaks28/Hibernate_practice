package com.lpu.relation;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class One2One {
    public static void main(String[] args){
        //hibernate relation is mainly used for joining the tables with primary and foreign key
        //4 types are there 1 to 1 , 1 to many , many to 1 , many to many

        // after creating the dto for 2 table we need to create the configuration

        Configuration cfg = new Configuration();
        cfg.configure();
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        PrimeMinisterDTO pdto = new PrimeMinisterDTO();
        pdto.setPid(101);
        pdto.setPname("trump");

        CountryDTO cdto = new CountryDTO();
        cdto.setCid(2);
        cdto.setCname("usa");
        cdto.setPdto(pdto);

        session.save(cdto);

//        CountryDTO countryDTO = session.load(CountryDTO.class, 1);
//        System.out.println(countryDTO.getCid()+" "+countryDTO.getCname());
//        PrimeMinisterDTO primeMinisterDTO = countryDTO.getPdto();
//        System.out.println(primeMinisterDTO.getPid()+" "+primeMinisterDTO.getPname());
        //here the object of pdto is joinied with cdto
        transaction.commit();
        session.close();
        sessionFactory.close();


    }
}
