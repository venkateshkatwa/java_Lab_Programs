// Reference source from Java-main.zip. See SOURCE_AUDIT.md.
package reports;
import transaction.account;
public class transactionreports
{
   public void report(account a)
   {
      System.out.println("Account details:");
      System.out.println("Account Number : "+a.accno());
      System.out.println("Balance : "+a.balance());
   }
}

