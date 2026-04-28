import java.util.Locale;
import java.util.Scanner;

/*
 * Copyright (c) 2025 Rajeswari Devi Guthula
 * All rights reserved.
 *
 * This file is part of the SimpleWebApp project.
 */
public class Email {
    private String firstName;
    private String lastName;
    private String password;
    private  String department;
    private String email;
    private String comanysuffix = "abccompany.com";
    private int defaultpasswordlength =10;
    private int mailBoxCapacity;
    private String alternativeEmail;

    //constructor to receive the first name and last name
    public Email(String firstName , String lastName){
         this.firstName = firstName;
         this.lastName = lastName;
//        System.out.println("Email created"+this.firstName +this.lastName);

        //Call a method asking for the department - return the department
        this.department = setDepartment();
        System.out.println("Department :"+ this.department);

        //Call a method that returns a random password

this.password = randomPassword(defaultpasswordlength);
        System.out.println("this is your password");
     System.out.println(this.password);

        //Combine Elements to generate email
        this.email = firstName.toLowerCase().trim()+"."+lastName.toLowerCase().trim()+"@"+department+"."+comanysuffix;
        System.out.println("Your Email"+this.email);

     }

    //Ask for the department
    public String setDepartment(){
        System.out.println(""" 
                Department Codes:
                1 FOR SALES
                2 FOR DEVELOPMENT
                3 FOR ACCOUNTING 
                0 FOR NONE
                Enter your department Code
                """);
        Scanner in = new Scanner(System.in);
        int departmentChoice = in.nextInt();
        switch (departmentChoice){
            case 1:return "Sales";
            case 2:return "dev";
            case 3:return "accunt";
            default:return " ";

        }
    }

    //Generate a random password
    private String randomPassword(int length){
        String passwordSet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789!@#$%";
        char[] password = new char[length];
        for (int i= 0; i<length ; i++)
        {
            int rand = (int)(Math.random() * passwordSet.length());
            password[i] = passwordSet.charAt(rand);
        }
        return new String(password);
    }

    //Ser the mailbox capacity
    public  void setMailBoxCapacity(int capacity){
        this.mailBoxCapacity = capacity;

    }
    // Set the alt email

    public void setAlternativeEmail(String alternativeEmail) {
        this.alternativeEmail = alternativeEmail;
    }


    //Change the password
public void changePassword(String password)
{
    this.password =password;
}

public int getMailBoxCapacity(){
        return mailBoxCapacity;
}
public String getAlternativeEmail(){
        return alternativeEmail;
}
public String getPassword(){
        return password;
}
public int getDefaultpasswordlength(){
        return defaultpasswordlength;
}

}
