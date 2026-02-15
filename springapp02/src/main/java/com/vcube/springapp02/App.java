package com.vcube.springapp02;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
	    System.out.println( "Hello World!" );
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		Product p1 =(Product) context.getBean("p1");
		System.out.println(p1.getPid());
		System.out.println(p1.getPname());
		System.out.println(p1.getQty());
		System.out.println(p1.getPrice());
		
		System.out.println("******************");
		Product p2 =(Product) context.getBean("p2");
		System.out.println(p2);
		System.out.println(p2.getPid());
		System.out.println(p2.getPname());
		System.out.println(p2.getQty());
		System.out.println(p2.getPrice());

		System.out.println("******************");
		Product p3 =(Product) context.getBean("p3");
		System.out.println(p3);
		System.out.println("ID " + p3.getPid());
		System.out.println("Name " + p3.getPname());
		System.out.println("quatity " + p3.getQty());
		System.out.println("price " + p3.getPrice());
		
		
		Product p4 =(Product) context.getBean("p3");
		System.out.println(p4);
    }
}
