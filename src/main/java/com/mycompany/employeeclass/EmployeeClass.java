/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeeclass;

/**
 *
 * @author femik
 */



public class EmployeeClass {

    public static void main(String[] args) {
       
        //Create Objects
        Employee Clerk = new Employee();
        Employee driver = new Employee();
       
        //set employees details
        Clerk.setEmpNum(345);
        Clerk.setEmpFirstName("John");
        Clerk.setEmpLastName("Smith");
        Clerk.setEmpSalary(5000.00);
       
        driver.setEmpNum(567);
        driver.setEmpFirstName("Mary");
        driver.setEmpLastName("Jones");
        driver.setEmpSalary(4500.00);
       
        //Display output
        System.out.println("Clerk Details:");
        System.out.println("Number: "+ Clerk.getEmpNum());
        System.out.println("Name: "+ Clerk.getEmpFirstName() + " " +Clerk.getEmpLastName());
        System.out.println("Salary: "+Clerk.getEmpSalary());
       
        System.out.println();
       
        System.out.println("Driver Details: ");
        System.out.println("Number: "+driver.getEmpNum());
        System.out.println("Name: "+driver.getEmpFirstName()+" "+driver.getEmpLastName());
        System.out.println("Salary: "+driver.getEmpSalary());
               
    }
}