package org.example;

import org.example.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import org.hibernate.query.Query;
import java.util.List;
import java.util.Objects;

public class all_Clauses_HQL_Quries {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();


    void from_clause(){
        Session session = factory.openSession();
        session.beginTransaction();
        System.out.println("This is OutPut Using FRom Clause -> ");
        List<Student> from = session.createQuery("FROM Student", Student.class)
                .list();
        for(Student s : from){
            System.out.println("Name -> "+ s.getName());
        }
    }

    void Select(){
        Session session= factory.openSession();
        session.beginTransaction();
        System.out.println("this is op using Select clause ->  ");
        List<Student> Select = session.createQuery(" SELECT s from Student s ", Student.class)
                .list();
        for(Student s : Select){
            System.out.println("Name -> "+ s.getName());
        }
    }

    void SelectSpecific(){
        Session session= factory.openSession();
        session.beginTransaction();
        System.out.println("this is op using Select clause ->  ");
        List<Objects[]> Select = session.createQuery(" SELECT s.name , s.age from Student s ", Objects[].class)
                .list();
        for(Object[] s : Select){
            System.out.println("Name -> "+ s[0]);
            System.out.println("age -> "+ s[1]);
        }
    }

    void Distinct(){
        Session session = factory.openSession();
        session.beginTransaction();
        System.out.println("this is op using Distinct clause ->  ");
        List<Integer> distinct = session.createQuery("SELECT DISTINCT s.age from Student s" , Integer.class)
                .list();
        for(Integer i: distinct){
            System.out.println(i);
        }
    }

    void Where_Clause(){
        Session session= factory.openSession();
        session.beginTransaction();
        List<Student> Select = session.createQuery(" SELECT s from Student s WHERE age>18  ", Student.class)
                .list();
        for(Student s : Select){
            System.out.println("Name -> "+ s.getName());
        }
    }

    void OrderBy(){
        Session session= factory.openSession();
        session.beginTransaction();
        System.out.println("Ordered list of specific item is -> ");
        List<Objects[]> students = session.createQuery(" SELECT  s.name , s.age from Student s ORDER BY s.age ASC", Objects[].class)
                .list();

        for (Object[] s : students) {
            System.out.println( s[0] + " " + s[1]);
        }
    }

    void Between(){
        Session session = factory.openSession();;
        session.beginTransaction();
                                                         //
        List<String> between = session.createQuery(" SELECT s.name  FROM Student s WHERE s.age BETWEEN 1 AND 20" , String.class)
                .list();
        for(String s : between){
            System.out.println("Name -> "+ s);
        }
    }
    void In(){
        Session session=factory.openSession();
        session.beginTransaction();

//        FROM Student s WHERE s.age IN(12,20)
        List<String>  in= session.createQuery("SELECT s.name  FROM Student s WHERE s.age IN (12,22)")
                .getResultList();
        System.out.println(in);
    }

    void Count(){
        Session session = factory.openSession();
        session.beginTransaction();
        Long count = session.createQuery("SELECT COUNT(s) FROM Student s", Long.class)
                .getSingleResult();
        System.out.println("Total number of Students are ->  "+ count);
    }

    void Sum(){
        Session session= factory.openSession();
        session.beginTransaction();
        System.out.println("Inside SUM FUnction ");
        Long sum = session.createQuery("SELECT SUM(s.age) FROM Student s " , Long.class)
                .getSingleResult();
        System.out.println("Total  of age is -> "+ sum);
    }

    void Avg (){
        Session session= factory.openSession();
        session.beginTransaction();

      Double avg=  session.createQuery("SELECT AVG(s.age) FROM Student s" ,Double.class)
              .getSingleResult();
        System.out.println("Avg of age is -> "+ avg);
    }

    void MAX() {
        Session session = factory.openSession();
        session.beginTransaction();

        Integer max = session.createQuery("SELECT MAX(s.age) FROM Student s ", Integer.class)
                .getSingleResult();
        System.out.println("Maximum of age is -> " + max);
    }

    void MIN(){
        Session session= factory.openSession();
        session.beginTransaction();

        Integer min = session.createQuery("SELECT MIN(s.age) FROM Student s ", Integer.class)
                .getSingleResult();
        System.out.println("MINIMUN amoung all the age is -> "+ min);
    }
    void GROPUBY(){
        Session session= factory.openSession();
        session.beginTransaction();
        List<Object[]> groupby= session.createQuery("SELECT s.age , COUNT(s) FROM Student s GROUP BY s.age", Object[].class)
                .list();

        for(Object[] s: groupby){
            System.out.println("Age = "+ s[0]+"  Count =  "+ s[1]);
        }
    }

    void HAVING(){
        Session session= factory.openSession();
        session.beginTransaction();

        List<Object[]> having= session.createQuery("SELECT s.age ,COUNT(s) FROM Student s GROUP BY s.age HAVING s.age>1",
                        Object[].class).list();

        for(Object[] s: having){
            System.out.println("Age = "+ s[0]+"  Count =  "+ s[1]);
        }


    }


}
