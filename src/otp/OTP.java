/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otp;

import java.util.Random;


/**
 *
 * @author divya
 */
public class OTP  {
    public static void main(String[] args) {
        Random random =new Random();
        String otp="";
        for(int i= 0; i<=3; i++){
            int digit=random.nextInt(10);
            otp += digit;
            
        }
        
        System.out.println(" OTP is : " +otp);
    }
    
}
