package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        while(true)
        {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insert Record");
            System.out.println("2. Delete Record");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            Session session = sf.openSession();
            Transaction tx = session.beginTransaction();

            switch(choice)
            {
                case 1:
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    Library lib = new Library(name, desc, new Date(), status);
                    session.save(lib);

                    System.out.println("Record Inserted Successfully");
                    break;

                case 2:
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();

                    Library l = session.get(Library.class, id);

                    if(l != null)
                    {
                        session.delete(l);
                        System.out.println("Record Deleted Successfully");
                    }
                    else
                    {
                        System.out.println("Record Not Found");
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    session.close();
                    sf.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }

            tx.commit();
            session.close();
        }
    }
}