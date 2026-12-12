// Reference source from Java-main.zip. See SOURCE_AUDIT.md.
package transaction;
public class account
{
   int accountnumber;
   double balance;
   public account(int an,double b)
   {
      accountnumber=an;
      balance=b;
   }
   public void deposit(double amt)
   {
      balance+=amt;
      System.out.println("Amount deposited");
   }
   public void withdraw(double amt)
   {
      if(amt<=balance)
      {
         balance-=amt;
         System.out.println("Amount Withdrawn");
      }
      else
         System.out.println("No Enough Balance");
   }
   public int accno()
   {
      return accountnumber;
   }
   public double balance()
   {
      return balance;
   }
}