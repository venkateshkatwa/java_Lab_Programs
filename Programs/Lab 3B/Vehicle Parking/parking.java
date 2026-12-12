// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
interface ParkingCharge
{
   int calculatecharge();
   void displayParkingDetails();
}
class VehicleParking
{
   int VehicleNumber;
   String VehicleType;
   int ParkingHours;
   VehicleParking(int vn,String vt,int ph)
   {
      VehicleNumber=vn;
      VehicleType=vt;
      ParkingHours=ph;
   }
}
class TwoWheeler extends VehicleParking implements ParkingCharge
{
   TwoWheeler(int vn,int ph)
   {
      super(vn,"Two Wheeler",ph);
   }
   public int calculatecharge()
   {
      if(ParkingHours<=2)
         return 20*ParkingHours;
      else
         return (20*2)+((ParkingHours-2)*10);
   }
   public void displayParkingDetails()
   {
      System.out.println("Vehicle Number : "+VehicleNumber);
      System.out.println("Vehicle Type : "+VehicleType);
      System.out.println("Parking Hours : "+ParkingHours);
      System.out.println("Parking Charges : Rs. "+calculatecharge());
   }
}
class FourWheeler extends VehicleParking implements ParkingCharge
{
   FourWheeler(int vn,int ph)
   {
      super(vn,"Four Wheeler",ph);
   }
   public int calculatecharge()
   {
      if(ParkingHours<=2)
         return 50*ParkingHours;
      else
         return (50*2)+((ParkingHours-2)*30);
   }
   public void displayParkingDetails()
   {
      System.out.println("Vehicle Number : "+VehicleNumber);
      System.out.println("Vehicle Type : "+VehicleType);
      System.out.println("Parking Hours : "+ParkingHours);
      System.out.println("Parking Charges : Rs. "+calculatecharge());
   }
}
class parking
{
   public static void main(String args[])
   {
      ParkingCharge p;
      System.out.println("NAME : Venkatesh Katwa");
      System.out.println("USN : 1BM26CS436T");
      System.out.println();
      p=new TwoWheeler (101,2);
      p.displayParkingDetails();
      p=new FourWheeler (102,4);
      p.displayParkingDetails();
   }
}
