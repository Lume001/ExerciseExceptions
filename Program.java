package POOudemy.ExercicioPoo6;

import POOudemy.ExercicioPoo6.Entities.Account;
import POOudemy.ExercicioPoo6.Entities.Exceptions.DomainLimit;

import java.util.Scanner;

public class Program {
    static void main(String[] args) throws DomainLimit {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter account data: ");
            System.out.println("Number: ");
            int number = sc.nextInt();
            sc.nextLine();
            System.out.println("Holder: ");
            String holder = sc.nextLine();
            System.out.println("Initial balance: ");
            double iBalance = sc.nextDouble();
            System.out.println("Withdraw limit: ");
            double with = sc.nextDouble();

            Account ac = new Account(number, holder, iBalance, with);

            System.out.println("Enter amount for withdraw: ");
            double wtd = sc.nextDouble();
            ac.withdraw(wtd);

            sc.close();
        }
        catch(DomainLimit e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
