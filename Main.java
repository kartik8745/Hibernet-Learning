
package org.example;

import org.example.dao.StudentDao;
import org.example.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

private  static  void getallData(){
    List<Student> data= studentService.getallData();
    for(Student s :data){
        System.out.println("Id is "+s.getId());
        System.out.println( "Name is  "+s.getName());
        System.out.println("Contaact name is "+ s.getContact());
        System.out.println("Email is "+s.getEmail());
        System.out.println("Age is "+  s.getAge());
        System.out.println();
        System.out.println();
    }
}

public static void allClauses(){
    Scanner sc = new Scanner(System.in);
    System.out.println("ENter choice accordingly -> ");
    all_Clauses_HQL_Quries hq = new all_Clauses_HQL_Quries();
    System.out.println("1 for from clause");
    System.out.println("2 for select clause ");
    System.out.println("3 for select specific data ");
    System.out.println("4 for Ordered by data ");
    System.out.println("5 for Distinct data ");
    System.out.println("6 for Where clause  ");
    System.out.println("7 for Between ckause ");
    System.out.println("8 for OrderBy clause ");
    System.out.println("9 for using IN clause ");
    System.out.println("10 for Count operation ");
    System.out.println("11 for SUM Operation");
    System.out.println(" 12 for AVG Operation ");
    System.out.println("13 for MAX Operation ");
    System.out.println("14 for MIN Operation ");
    System.out.println("15 for GROUP BY operation ");
    System.out.println("16 for HAVING operation");
    int choice1 = sc.nextInt();
    switch (choice1){
        case 1:{ hq.from_clause(); break; }
        case 2:{ hq.Select(); break; }
        case 3:{ hq.SelectSpecific(); break; }
        case 4:{ hq.OrderBy(); break; }
        case 5:{ hq.Distinct(); break; }
        case 6:{ hq.Where_Clause(); break; }
        case 7:{ hq.Between(); break; }
        case 8:{ hq.OrderBy(); break;}
        case 9:{ hq.In(); break; }
        case 10:{ hq.Count();  break; }
        case 11:{ hq.Sum(); break; }
        case 12 :{ hq.Avg(); break; }
        case 13 :{ hq.MAX(); break; }
        case 14 :{ hq.MIN(); break; }
        case 15:{hq.GROPUBY(); break; }
        case 16 :{ hq.HAVING(); break; }
    }
}
    public static void main(String[] args) {

        StudentDao studentDao = new StudentDao();
        studentService studentService= new studentService();
        Scanner sc = new Scanner(System.in);
        int choice ;
        do {
     System.out.println("1 for adding new data ");
     System.out.println("2 for view data ");
     System.out.println("3 for update ");
     System.out.println("4 for delete student data ");
        System.out.println("5 for viewing all data ");
        System.out.println("6 for deleting all the data ");
        System.out.println("7 for choicing which clause to use ");
        System.out.println("0 for exit ");
        System.out.println("Enter your choice ->  ");

        choice= sc.nextInt();
        switch (choice){
            case 1: { studentDao.saveStudent(); break; }
            case 2:{  System.out.println("enter Id of Student to find ");
                int id = sc.nextInt(); studentDao.readData(id); break; }
            case 3:{ studentDao.updateStudent();break;}
            case 4:{ studentDao.deleteData();break;}
            case 5:{ getallData();break;}
            case 6:{studentService.deleteAll();}
            case 7:{ allClauses();}
            default:{ System.out.println("Invalid input ");
            }
        }
        } while (choice != 0);



    }
}
