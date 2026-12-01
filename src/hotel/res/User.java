/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel.res;

/**
 *
 * @author Trojan
 */
public class User {
    protected String uid;
    protected String email;
    protected String name;
    protected String role;
    
    public User() {
        this.uid = null;
        this.email = null;
        this.name = null;
        this.role = "guest";
    }
    //get the current user's role
    public String getRole(){
        return this.role;
    }
}
