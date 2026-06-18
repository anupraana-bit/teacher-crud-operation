package com.globaljobsnepal.pcps;

import com.globaljobsnepal.pcps.model.Student;
import com.globaljobsnepal.pcps.model.Teacher;
import com.globaljobsnepal.pcps.service.StudentService;
import com.globaljobsnepal.pcps.service.TeacherService;

/**
 * -------------------------------------------------------------
 * |   Author      : Himal Rai
 * |   Department  : JAVA
 * |   Company     : DIGI Hub
 * |   Created     : 6/8/2026 7:34 AM
 * -------------------------------------------------------------
 */
public class Main {
    public static void main(String[] args) throws Exception {
        StudentService studentService = new StudentService();

        Student student = new Student(2,"Hari",20,"female");
        studentService.updateStudent(student);

        TeacherService teacherService = new TeacherService();

        Teacher teacher = new Teacher(1, "Ram", 35, "male", "Mathematics");
        teacherService.insert(teacher);
    }
}
