package com.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.entity.Employee;

public class Mainclass {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("springbeans.xml");
		Employee e1 = context.getBean("emp" ,Employee.class);
//		e1.setEmpId(141);
//		e1.setName("Aarti");
//		e1.setCity("Pune");
		System.out.println(e1);
	}

}
