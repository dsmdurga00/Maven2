package com.durga;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.durga.resource.ConfigFile;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(ConfigFile.class);
        
       JdbcTemplate temp =  context.getBean(JdbcTemplate.class);
       
       int rollno = 102;
       String name = "Durgesh";
       double marks = 90.6;
       
       String insert = "INSERT INTO student VALUES(?,?,?)"; 
       
      int count =  temp.update(insert,rollno,name,marks);
      
      if(count>0) {
    	  
    	  System.out.println("Student Details Inserted");
      }
      else
      {
    	  System.out.println("Student Details not Inserted");
      }
    }
}
