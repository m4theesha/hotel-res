/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.res;

/**
 *
 * @author Trojan
 */
public class Staff extends User{
    private String position;
    private int phone;
    
    public Staff(String id, String email, String name, String role, String pos, int phone){
        //set super class attributes
        super.uid = id;
        super.email = email;
        super.name = name;
        super.role = role;
        //set this class attributes
        this.position = pos;
        this.phone = phone;
    }
    
    public String getUid(){
        return super.uid;
    }
    
    public String getEmail(){
        return super.email;
    }
    
    public String getName(){
        return super.name;
    }
    
    @Override
    public String getRole(){
        return "staff";
    }
    
    public String getPos(){
        return this.position;
    }
    
    public int getPhone(){
        return this.phone;
    }
}
