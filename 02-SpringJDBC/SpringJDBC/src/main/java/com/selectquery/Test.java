package com.selectquery;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class Test {
    public static void main(String[] args) {
//        Using XML config file
//        ApplicationContext context = new ClassPathXmlApplicationContext("libraryconfig.xml");

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(JavaConfig.class);
        LibraryDao libraryDao = context.getBean("libraryDao", LibraryDao.class);

        //select Single record
        Library bookDetails = libraryDao.getBookDetails(1103);
        System.out.println(bookDetails+"\n");

        //  Select Multiple records
        List<Library> allDetails = libraryDao.getAllBooks();
        for (Library b: allDetails){
            System.out.println(b);
        }

    }
}
