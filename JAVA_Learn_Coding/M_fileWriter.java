					// Write on file By (FileWriter) 

import java.io.*;
                    
class M_fileWriter{
                    
    public static void main(String[] args) throws IOException{
                        
    try
    {
        FileWriter f=new FileWriter("C:\\Users\\Subhamoy Maity\\OneDrive\\Desktop\\subhamoy maity 34");
        try
        {
            f.write("java programming is the best programming language in this world");
        }
        finally
            {
            f.close();
        }
        System.out.println("Successfully data have written");
    }	
        catch(IOException i)
        {
            System.out.println(i);
        }
    }
    }
                                                     //Incorrect code
               /*                                                   
                    
                    import java.io.FileWriter;
                    
                    import java.io.*;
                    
                     class M_fileWriter {
                    
                        public static void main(String[] args) throws IOException{
                        
                            FileWriter f=new FileWriter("C:\\Users\\Subhamoy Maity\\OneDrive\\Desktop\\Learn coding3.txt");
                            
                                f.write("java programming is the best programming language in this world");
                            System.out.println("Successfully data have written");
                        }
                    }
                   */   