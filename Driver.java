import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Driver
{
	public static void main(String[] args) 
	{
	    try 
	    {
	        FileWriter writer = new FileWriter("cruiseShips.json");
	        
	        File f = new File("ships.dat");
		    Scanner input = new Scanner(f);
		    
		    if(input.hasNextLine())
		    {
		        //Create an array called theParts that splits each line of my data when a ";" appears.
		        String[] theParts = input.nextLine().split(";");
		        
		        // Add a opening sqaure bracket in the beginning followed by a nextline.
		        writer.write("[" + "\n");
		        
		        
		        /*
                 * This for loop iterates through the individual lines of my data, adding them to a .json file.
                 */
		        for (int i = 0; i < theParts.length; i++)
		        {
		            CruiseShip cs = new CruiseShip(theParts[i]);
		            System.out.println(cs.toJSON());
		            
		            // If the loop hasn't reached the last line, continue to add "," at the end.
		            if (i != theParts.length-1)
                    {
                    writer.write("\t" + cs.toJSON() + "," + "\n");
                    writer.write("\n");
                    System.out.println();
                    } 
                    
                    // If the loop has reached the last line, don't add a comma to follow JSON syntax.
                    else if (i == theParts.length-1)
                    {
                        writer.write("\t" + cs.toJSON());
                    }
        
		            }
		            
		            // Add a closing sqaure bracket at the end.
	                writer.write("\n" + "]");
		    }
		    
		    //Close both the input and the writer.
            input.close();
            writer.close();
	    } 
	    
	        catch(IOException e) 
	        {
	            System.err.println(e);
	        }
	
	}
}
