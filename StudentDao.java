package org.example.dao;

import org.example.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static jdk.internal.org.jline.utils.Colors.s;

public class StudentDao {
    Scanner s = new Scanner(System.in);
    private static SessionFactory factory;

    public StudentDao(){
         factory= new Configuration().
                 configure().
                 addAnnotatedClass(Student.class).
                 buildSessionFactory();

    }

    public  static  Student userInput() {
        Scanner s = new Scanner(System.in);
             System.out.println("Enter name , email , contact  , age  one by one ->  ");
             String name = s.next();
             String email = s.next();
             String contact = s.next();
             int age=s.nextInt();

        Student student= new Student( name, email, age,contact);

          return  student;
    }

    public void saveStudent( ){
        Session session= factory.openSession();
        Transaction tr = session.beginTransaction();
        try{

             Student l=   StudentDao.userInput();
                session.persist(l);
            tr.commit();
            System.out.println("Student added Successfully!");
            }
         catch (RuntimeException e) {
            if(tr!=null){
                tr.rollback();
            }
            throw new RuntimeException(e);
        }
        finally {
            session.close();
        }
    }

    public void updateStudent(){
        Session session = factory.openSession();
        Transaction tr = session.beginTransaction();
        System.out.println("Enter id to be update -> ");
        int id = s.nextInt();
        try{
            Student st1= session.find(Student.class ,id);
            System.out.println("Enter name , email , contact  , age  one by one ->  ");
            String name = s.next();
            String email = s.next();
            String contact = s.next();
            int age=s.nextInt();
            st1.setName(name);
            st1.setEmail(email);
            st1.setContact(contact);
            st1.setAge(age);
            tr.commit();

        } catch(RuntimeException e ){
            e.printStackTrace();
            tr.rollback();
        }
    }

    public void readData(int i){
        Session session= factory.openSession();
            Transaction tr = null;
        try{
        Student s = session.find(Student.class , 2);
            System.out.println("Id is "+s.getId());
        System.out.println( "Name is  "+s.getName());
        System.out.println("Contaact name is "+ s.getContact());
        System.out.println("Email is "+s.getEmail());
            System.out.println("Age is "+  s.getAge());
        } catch (RuntimeException r){
            tr.rollback();
            r.printStackTrace();

        }
    }

    public void deleteData(){
        Session session= factory.openSession();
        Transaction tr= session.beginTransaction();
        try {
            System.out.println("Enter id to be delete -> ");
            int id = s.nextInt();
            Student s = session.find(Student.class , id);
            session.remove(s);
            tr.commit();
            System.out.println("Student removed Successfully !!");
        } catch (RuntimeException e) {
            tr.rollback();
            throw new RuntimeException(e);
        }
    }

    public static List getallData(){
        List<Student> allData = new ArrayList<>();
        Session session = factory.openSession();
        allData= session.createQuery("From Student", Student.class)
                .list();
        return allData;
    }



}
