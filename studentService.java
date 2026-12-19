package org.example;

import org.example.dao.StudentDao;
import org.example.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class studentService {

SessionFactory factory= new Configuration()
        .configure()
        .addAnnotatedClass(Student.class)
        .buildSessionFactory();


    public static List getallData(){ return StudentDao.getallData(); }

    public void deleteAll() {
        Session session = factory.openSession();
        Transaction tr = session.beginTransaction();
       int  allDataForDelete = session.createMutationQuery(" DELETE FROM Student").executeUpdate();
       tr.commit();
       System.out.println( allDataForDelete+"  Student removed Successfully !!");


    }
}
