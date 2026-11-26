package org.example;

public class Main {

    public static void main(String[] args) {

        Manager manager = new Manager();
        manager.setName("Rahul");
        manager.setEmployeeId(101);
        manager.setSalary(50000);
        manager.setTeamSize(5);

        Developer developer = new Developer();
        developer.setName("Priya");
        developer.setEmployeeId(102);
        developer.setSalary(40000);
        developer.setProgrammingLanguage("Java");

        Employee employee1 = manager;
        Employee employee2 = developer;

        System.out.println("Manager Details:");
        System.out.println("Name: " + manager.getName());
        System.out.println("Employee ID: " + manager.getEmployeeId());
        System.out.println("Team Size: " + manager.getTeamSize());
        System.out.println("Bonus: " + employee1.calculateBonus());

        manager.performDuties();

        System.out.println();

        System.out.println("Developer Details:");
        System.out.println("Name: " + developer.getName());
        System.out.println("Employee ID: " + developer.getEmployeeId());
        System.out.println("Programming Language: " + developer.getProgrammingLanguage());
        System.out.println("Bonus: " + employee2.calculateBonus());

        developer.performDuties();
    }
}