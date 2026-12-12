// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import transaction.account;
import reports.transactionreports;
class bank
{
   public static void main(String args[])
   {
      System.out.println("NAME : Venkatesh Katwa");
      System.out.println("USN : 1BM26CS436T");
      System.out.println();
      account a=new account(1001,5000.00);
      a.deposit(2000.00);
      a.withdraw(6000.00);
      transactionreports t=new transactionreports();
      t.report(a);
   }
}