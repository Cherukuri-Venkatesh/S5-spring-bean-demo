package com.klu;

import java.lang.SuppressWarnings;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanConfigAnnotationsDemo 
{

	public static void main(String[] args) 
	{   
		@SuppressWarnings("resource")
		ApplicationContext cont= new AnnotationConfigApplicationContext(BeanConfig.class);
		//class path is used for using xml
		Student s1=cont.getBean(Student.class);
		s1.display();

	}

}
