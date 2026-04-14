/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeeclass;

/**
 *
 * @author femik
 */
class Employee {
   
    private int empNum;
    private String empLastName;
    private String empFirstName;
    private double empSalary;
   
    //Getter for empNum
    public int getEmpNum(){
       
        return empNum;
    }
   
    //Setter for empNum;
    public void setEmpNum(int emp){
        empNum = emp;
    }
   
    //Getter for empLastName
    public String getEmpLastName(){
        return empLastName;
    }
   
    //Setter for empLastName
    public void setEmpLastName(String name){
    empLastName = name;
}
    //Getter for empFirstName
    public String getEmpFirstName(){
        return empFirstName;
    }
   
    //Setter for empFirstName
    public void setEmpFirstName(String name){
        empFirstName = name;
    }
   
    //Getter for empSalary
    public double getEmpSalary(){
        return empSalary;
    }
   
    //Setter for empSalary
    public void setEmpSalary(double sal){
        empSalary = sal;
    }
   
}
