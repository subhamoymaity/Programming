import java.io.*;
public class M_fileReader {
	public static void main(String[] args) {

		try{
			FileReader f=new FileReader("C:\\Users\\Subhamoy Maity\\OneDrive\\Desktop\\subhamoy maity 34");
			try{
				int i;
				while((i=f.read())!=-1)
			 	{
				 System.out.print((char)i);
			 	}
			}
			finally{
				f.close();
				System.out.println("\nFile closed.");
			}
		}
		catch(IOException e){
			System.out.println("Exception handled.");
		}
			
	}		
}

/*
import java.io.*;
public class M_fileReader {
	public static void main(String[] args) throws IOException{

			FileReader f=new FileReader("C:\\Users\\Subhamoy Maity\\OneDrive\\Desktop\\subhamoy maity 34");
			
				int i;
				while((i=f.read())!=-1)
			 	{
				 System.out.print((char)i);
			 	}
			}
		
		}
			
			

 */
