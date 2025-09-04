package com.jspiders.Springdemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Springdemo.dto.Student;

public class App 
{
    public static void main(String[] args) 
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("META-INF/beans.xml");
        System.out.println("IoC container created!!");
        System.out.println(context.getBean(Student.class));
        
    }
}
