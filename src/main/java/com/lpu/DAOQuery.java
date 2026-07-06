package com.lpu;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;


import java.util.List;


public class DAOQuery {
    public static void main(String[] args){
        // query is another hibernate persistence object
        // with the help of the query we can perform hibernate query operation
        // hibernate query => object oriented query
        //how we can perform operation on multiple rows/records in hibernate
        //we need to use query
        //how to use it??
        // there are two steps to follow
        // 1> Create query object
        // 2> process the query

        Configuration cfg = new Configuration();
        cfg.configure();
        SessionFactory sessionFactory =  cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        // read or fetch multiple records

//        Query query = session.createQuery("from MyDTO");
//        List<MyDTO> list = query.list();//list of collection, here i know i am dealing with the dto table
//        // here i am using generic so i dont have to perform upcast and downcast
//
//        for(MyDTO dto: list){
//            System.out.println(dto.getId()+", "+dto.getName());
//
//        }


        // 2. update operation on multiple rows/records
//        Query query = session.createQuery("update MyDTO set score=60");
//        int i = query.executeUpdate();
//        System.out.println("row affection: "+i);


        // 3. delete operation multiple records
        Query query = session.createQuery("delete from MyDTO");
        int i = query.executeUpdate();
        System.out.println("row affected: "+i);
        transaction.commit();
        session.close();
        sessionFactory.close();



    }
}
