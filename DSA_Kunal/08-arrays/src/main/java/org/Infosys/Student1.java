package org.Infosys;


import java.util.ArrayList;
import java.util.Scanner;

public class Student1 {
   private String name;
   private int roll;
   private String gmail;
   private long mobileNo;
   private double incentive;

   public long getMobileNo() {
      return mobileNo;
   }

   public void setMobileNo(long mobileNo) {
      this.mobileNo = mobileNo;
   }

   public double getIncentive() {
      return incentive;
   }

   public void setIncentive(double incentive) {
      this.incentive = incentive;
   }

   public int getRoll() {
      return roll;
   }
   public void setRoll(int roll) {
      this.roll = roll;
   }
   public String getName() {
      return name;
   }
   public void setName(String name) {
      this.name = name;
   }
   public String getGmail() {
      return gmail;
   }
   public void setGmail(String gmail) {
      this.gmail = gmail;
   }
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      Student[] bean = new Student[3];

      for (int i = 0; i < bean.length; i++) {

         Student st = new Student();

         System.out.println("Enter name:");
         st.setName(sc.nextLine());

         System.out.println("Enter roll:");
         st.setRoll(sc.nextInt());
         sc.nextLine();

         System.out.println("Enter gmail:");
         st.setGmail(sc.nextLine());

         bean[i] = st;

      }

      double totalIncentive=0.0D;
      double avarageIncentive=0.0D;
      double maxIncentive=0.0D;
      double minIncentive=0.0D;



      System.out.println("\n--- Student Details ---");
      for (Student s : bean) {
         System.out.println("Name: " + s.getName());
         System.out.println("Roll: " + s.getRoll());
         System.out.println("Gmail: " + s.getGmail());
         System.out.println("-----------------------");
         totalIncentive=totalIncentive+s.getIncentive();
      }
      System.out.println("TotalIncentive "+totalIncentive);
   }

}

