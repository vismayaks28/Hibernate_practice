package com.lpu;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class DAOSessionCRUDOperation {
    //persistence logic means DB operation
    public static void main(String[] args) {
        //persistence object from hibernate
        // session factory, session , configuration and transaction these are persistence object
        Configuration cfg = new Configuration();
        cfg.configure();// it will parse the hibernate.cfg.xml file into readable
        SessionFactory sf =  cfg.buildSessionFactory();//establish the connection
        Session ss = sf.openSession();// connection will be open , now
        // with the help of session we can perform crud operation

        //1.create operation

//        Transaction transaction = ss.beginTransaction();
//        MyDTO dto = new MyDTO();
//        dto.setId(102);
//        dto.setName("sree");
//        ss.save(dto);// When you save by default auto commit mode is disabled in hibernate
//        System.out.println("db is completed");
//        transaction.commit();// commiting the data into database without transaction or  commiting the database will not be affected


        //reading the existing data we dont need transaction
        //2. Read Operation

//        MyDTO dto = ss.load(MyDTO.class, 101); // select query and where condition id = 101
//        System.out.println(dto.getId()+", "+dto.getName());

        // Update operation
        // for updation we need transaction
//        Transaction tx = ss.beginTransaction();
//         MyDTO dto = ss.load(MyDTO.class, 102);
//         dto.setName("Don");
//         ss.update(dto);
//         tx.commit();


        //4.delete operation
        Transaction tx = ss.beginTransaction();
        MyDTO dto = ss.load(MyDTO.class, 101);
        ss.delete(dto);
        tx.commit();
        ss.close();
        sf.close();
        System.out.println("DB operation is completed");






    }
}
