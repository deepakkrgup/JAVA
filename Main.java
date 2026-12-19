// // You are using Java
// import java.util.*;
// class Student
// {
//     private int roll_no;
//     private String name;
//     private int age;
    
//     public int getRoll()
//     {
//         return roll_no;
//     }
    
//     public void setRoll(int r)
//     {
//         roll_no = r;
//     }
    
//     public String getName()
//     {
//         return name;
//     }
    
//     public void setName(String n)
//     {
//         name = n;
//     }
    
//     public int getAge()
//     {
//         return age;
//     }
    
//     public void setAge(int a)
//     {
//         if(a>16)
//         {
//             age = a;
//         }
//     }
// }
// class getset
// {
//     public static void main(String args[])
//     {
//         Student ob = new Student();
//         ob.setName("Deepak Kumar");
//         ob.setAge(13);
//         ob.setRoll(47);
//         System.out.println("My name is "+ob.getName());
//         System.out.println("I am "+ob.getAge()+" years old");
//         System.out.println("My roll number is "+ob.getRoll());
//     }
// }

// class BankAccount
// {
//     private double balance;
    
//     public void deposit(double amount)
//     {
//         if(amount>0)
//         {
//             balance = balance + amount;
//         }
//     }
    
//     public void withdrawal(double amount)
//     {
//         if(amount>0 && amount <= balance)
//         {
//             balance = balance - amount;
//         }
//     }
    
//     public double getBalnce()
//     {
//         return balance;
//     }
// }
// class getset
// {
//     public static void main(String args[])
//     {
//         BankAccount ob = new BankAccount();
//         ob.deposit(10000.50);
//         System.out.println(ob.getBalnce());
//         ob.withdrawal(5000.50);
        
//         System.out.println(ob.getBalnce());
//     }
// }



// encapsulation is a mechanism for data hidden and access to the data is controlled using methods such as getter and setter


