package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. View by ID");
        System.out.println("3. Update");
        System.out.println("4. Delete");

        int choice = sc.nextInt();

        switch(choice)
        {
            case 1:
                session.beginTransaction();

                Hospital h = new Hospital(
                        "Apollo Hospital",
                        "Multi-speciality",
                        new Date(),
                        "Active"
                );

                session.save(h);

                session.getTransaction().commit();

                System.out.println("Inserted ID: " + h.getId());
                break;

            case 2:
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                Hospital obj = session.get(Hospital.class, id);

                if(obj != null)
                    System.out.println(obj);
                else
                    System.out.println("Not Found");

                break;

            case 3:
                System.out.print("Enter ID to update: ");
                int uid = sc.nextInt();
                sc.nextLine();

                Hospital uh = session.get(Hospital.class, uid);

                if(uh != null)
                {
                    session.beginTransaction();

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new status: ");
                    String newStatus = sc.nextLine();

                    uh.setName(newName);
                    uh.setStatus(newStatus);

                    session.update(uh);

                    session.getTransaction().commit();

                    System.out.println("Record Updated");
                }
                else
                {
                    System.out.println("Record not found");
                }
                break;

            case 4:
                System.out.print("Enter ID to delete: ");
                int did = sc.nextInt();

                Hospital dh = session.get(Hospital.class, did);

                if(dh != null)
                {
                    session.beginTransaction();

                    session.delete(dh);

                    session.getTransaction().commit();

                    System.out.println("Record Deleted");
                }
                else
                {
                    System.out.println("Record not found");
                }
                break;
        }

        session.close();
        factory.close();
        sc.close();
    }
}