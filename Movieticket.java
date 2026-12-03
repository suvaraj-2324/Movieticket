import java.io.*;
import java.util.*;

class Movieticket{
public static void main(String[]args){
int ticketprice=200;
int discount = 0;
int pay;
Scanner sc= new Scanner(System.in); 
System.out.println("Enter your age :");
int age = sc.nextInt();
if(age<5){
System.out.println("free");
}
else if(age>=5 && age<=12){
discount = (ticketprice*50)/100;
pay = ticketprice - discount;
System.out.println("the ticket price for you:"+pay);
}
else if(age>=13&& age<=17){
discount = (ticketprice*75)/100;
pay =ticketprice - discount;
System.out.println("The ticket price for you:"+pay);
}
else if(age>=18 && age<=59){
System.out.println(ticketprice);
}
else{
discount=(ticketprice*40)/100;
pay = ticketprice - discount;
System.out.println("Ticket price for you:" +pay);
}
}
}
