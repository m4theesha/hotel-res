/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.res;

import java.sql.Date;

/**
 *
 * @author Trojan
 */
public class Guest extends User {
    private int phone;
    private String address;
    private String gender;
    private String dob;
    
    public Guest(String id, String email, String name, String role, int phone, String add, String gender, String dob){
        //set super class attributes
        super.uid = id;
        super.email = email;
        super.name = name;
        super.role = role;
        //set this class attributes
        this.phone = phone;
        this.address = add;
        this.gender = gender;
        this.dob = dob;
    }
    
    @Override
    public String getRole(){
        return "guest";
    }
}
