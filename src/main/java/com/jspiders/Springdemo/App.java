package com.jspiders.Springdemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Springdemo.dto.Bike;
import Springdemo.dto.Car;
import Springdemo.dto.Student;

public class App 
{
    public static void main(String[] args) 
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("META-INF/beans.xml");
        System.out.println("IoC container created!!");
        System.out.println(context.getBean("student1",Student.class));
        System.out.println(context.getBean(Car.class));
        System.out.println(context.getBean(Bike.class));
        
       // context =new FileSystemXmlApplicationContext("xml-file");
    }
}
