package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    /*A.1
    * 1.დაიბეჭდება 50
    * 2.რადგან x არის y-ზე მეტი და სრულდება პირველივე პირობა
    *A.2
    * ციკლი გაიშვება 4-ჯერ, რადგან ქაუნთი არის საწყისად 1,2,3 და 4 რადგან ნაკლები ან ტოლობა წერია
    * დაიბეჭდება 1,2,3,4
    * A.3
    *  დაიბეჭდება j a v a, ყველა სიმბოლო ახალ ხაზზე
    *  რაკი სიტყვა არის 4 სიმბოლოიანი, ციკლიც 4ჯერ გაეშვება
    * A.4
    *
    * */

    static void main() {

        Scanner scanner = new Scanner(System.in);

        String username;
        String password;
        int attempts = 3;

        while(attempts>0) {
            System.out.println("Enter username:");
            username=scanner.nextLine();
            System.out.println("Enter password:");
            password=scanner.nextLine();


            if (attempts > 0 && username.equals("admin") && password.equals("123")){
                System.out.println("Login Successful");
                break;
            }
            else if (attempts > 0 && !username.equals("admin") && !password.equals("123")){
                attempts--;

                if (password.length()<1){
                    System.out.println("Password length should be at least 1!");
                }
                System.out.println("Login Failed");
                if (attempts == 0) {
                    System.out.println("Account Blocked");
                }
            }
        }
    }
}
