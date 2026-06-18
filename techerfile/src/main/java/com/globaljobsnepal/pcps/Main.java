package com.globaljobsnepal.pcps;

import com.globaljobsnepal.pcps.model.Teacher;
import com.globaljobsnepal.pcps.service.TeacherService;

/**
 * -------------------------------------------------------------
 * |   Author      : Himal Rai
 * |   Department  : JAVA
 * |   Company     : DIGI Hub
 * |   Created     : 6/8/2026
 * -------------------------------------------------------------
 */
public class Main {
    public static void main(String[] args) throws Exception {
        TeacherService teacherService = new TeacherService();

        // Create table (run once, then comment out)
        teacherService.createTable();

        // Insert
        Teacher teacher = new Teacher(1, "Ram Sharma", 45, "male", "Computer Engineering", "Associate Professor", "ram@college.edu");
        teacherService.insert(teacher);

        // Get
        Teacher fetched = teacherService.getTeacher(1);
        System.out.println(fetched);

        // Update
        teacher.setDesignation("Professor");
        teacherService.updateTeacher(teacher);

        // Delete
        // teacherService.deleteTeacher(1);
    }
}