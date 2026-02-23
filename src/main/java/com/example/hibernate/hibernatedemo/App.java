package com.example.hibernate.hibernatedemo;

import java.util.Scanner;

import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.mysql.cj.Session;
import com.mysql.cj.xdevapi.SessionFactory;



/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	//load hibernate configuration()
    	 Scanner sc =new Scanner(System.in);
    	StandardServiceRegistry ssr =new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata md=new MetadataSources(ssr).getMetadataBuilder().build();  
        org.hibernate.SessionFactory sf=md.buildSessionFactory();
        org.hibernate.Session s=sf.openSession();
        org.hibernate.Transaction t=s.beginTransaction();
        login l =new login();
        System.out.println("enter email");
        l.setEmail(sc.next());
        System.out.println("enter password");
        l.setPassword(sc.next());
        System.out.println("enter name");
        l.setName(sc.next());  
        s.persist(l);
        t.commit();
        sf.close();
        s.close();
        System.out.println("data inserted");
    }
}
