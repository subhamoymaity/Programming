package org.Infosys;

import java.util.ArrayList;
import java.util.Scanner;

public class Student {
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
      ArrayList<Student> bean = new ArrayList<>();

      System.out.println("Enter number of students:");
      int n = sc.nextInt();
      sc.nextLine(); // consume leftover newline

      for (int i = 0; i < n; i++) {
         Student st = new Student();

         System.out.println("Enter name:");
         st.setName(sc.nextLine());

         System.out.println("Enter roll:");
         st.setRoll(sc.nextInt());
         sc.nextLine();

         System.out.println("Enter gmail:");
         st.setGmail(sc.nextLine());

         System.out.println("Enter incentive:");
         st.setIncentive(sc.nextDouble());
         sc.nextLine();

         bean.add(st);
      }

      double totalIncentive = 0;
      double maxIncentive = Double.MIN_VALUE;
      double minIncentive = Double.MAX_VALUE;

      System.out.println("\n--- Student Details ---");
      for (Student s : bean) {
         System.out.println("Name: " + s.getName());
         System.out.println("Roll: " + s.getRoll());
         System.out.println("Gmail: " + s.getGmail());
         System.out.println("Incentive: " + s.getIncentive());
         System.out.println("-----------------------");

         totalIncentive += s.getIncentive();
         maxIncentive = Math.max(maxIncentive, s.getIncentive());
         minIncentive = Math.min(minIncentive, s.getIncentive());
      }

      double averageIncentive = totalIncentive / bean.size();

      System.out.println("Total Incentive: " + totalIncentive);
      System.out.println("Average Incentive: " + averageIncentive);
      System.out.println("Max Incentive: " + maxIncentive);
      System.out.println("Min Incentive: " + minIncentive);
   }
}
