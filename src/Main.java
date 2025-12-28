package org.example;

public class Main {
    public static void main(String[] args) {
        Human employee = new Employee(30, "Alina", false,
                "Developer", 500000);

        Student student = new Student(19, "Gaziza", true,
                "AITU",3.5);
        Istudy student1= new Student(20, "Aidana", true, "AITU",3.2);

        employee.introduce();
        System.out.println(employee.getInfo());

        student1.study();
        System.out.println(student1.getUniversity());

        student.showGpa();
        System.out.println(student.getInfo());

        Iwork worker = new Employee(35, "Asyl", false,
                "Manager", 800000);
        worker.work();
        System.out.println(worker.getSalary());
    }
}