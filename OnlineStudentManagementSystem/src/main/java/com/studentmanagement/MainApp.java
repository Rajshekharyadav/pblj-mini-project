package com.studentmanagement;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.studentmanagement.config.AppConfig;
import com.studentmanagement.controller.StudentController;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        StudentController controller = context.getBean(StudentController.class);
        controller.performDemo();

        context.close();
    }
}
