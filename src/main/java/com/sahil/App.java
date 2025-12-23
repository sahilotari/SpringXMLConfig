package com.sahil;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    { 
        
        // Create Alien object without new keyword
        // Alien a = new Alien();
        // a.code();

        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Alien a  = context.getBean("alien", Alien.class);
        // a.setAge(21);
        System.out.println(a.getAge());
        a.code();


        // Desktop object will be created only when it is needed first time when property
        // lazy-init=true set in spring.xml
        // Desktop desktop = context.getBean("computer2", Desktop.class);
        // desktop.compile();
    }
}
