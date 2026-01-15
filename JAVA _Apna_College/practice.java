class practice{ 
    int roll;
   float marks;
   String name;
   
   public void setData(int roll,float marks,String name){  
    this.roll=roll;
   this.marks=marks;  
   this.name=name;
   }
   
   public void setData(){  
    roll=29;  
    marks=66.5f;  
    name="Pratim";
   }
   
   
   public void display(){  
    System.out.println("My roll is "+roll);
   
   System.out.println("My marks is "+marks);  
   System.out.println("My name is "+name);
   }
   
   public static void main(String [] args){  
    practice s1=new practice();  
    s1.setData(29,68.8f,"Subhamoy"); 
     s1.display();
   }
   }
   
