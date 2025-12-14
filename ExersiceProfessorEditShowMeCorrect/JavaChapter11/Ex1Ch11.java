 /*
===========================================================================================================
  * Write a method to count the number of countries which end with an alphabet "a" from a text file 
called Countries.txt: 
Cambodia 
Thailand 
China 
Japan 
Canada 
Singapore 
Turkey 
Columbia 
Austria 
===========================================================================================================
  */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class Ex1Ch11{
    public static void main(String[] args) {
        int count = 0; // counter for countries ending of the letter 'a'
//===========================================================================================================
        try {
            // create fulle and write into file name countries.txt(note)
            FileWriter TextConutry = new FileWriter("Countries.txt");
            TextConutry.write("Cambodia\n");
            TextConutry.write("Thailand\n");
            TextConutry.write("China\n");
            TextConutry.write("Japan\n");
            TextConutry.write("Canada\n");
            TextConutry.write("Singapore\n");
            TextConutry.write("Turkey\n");
            TextConutry.write("Columbia\n");
            TextConutry.write("Austria\n");
            TextConutry.close();// Close the Filewriter to save the data
//===========================================================================================================
            // open the file to reading data
            BufferedReader Reader = new BufferedReader(new FileReader("Countries.txt"));
            String line; // this is hold each other line (country name) form file countries.txt in note 
//===========================================================================================================
            // Read each line from the file until the end found letter a
            while ((line = Reader.readLine()) != null){
                String countryName = line.trim().toLowerCase();// remove space(using trim()) and make lowercase
                // check if the countries name ends with the letter 'a' 
                if(countryName.endsWith("a")){
                    count++; // if yes, increase the counter
                }
            }
//===========================================================================================================
            Reader.close(); //Always close the reader
//===========================================================================================================
            // display output count of the country ending with 'a'
           System.out.println("Nnumber of the countries ending with letter 'a': "+count);
        } catch (Exception e) {
            // handle any errors (ex:file not found, IO error)
            System.out.println(e);
        }
    }
}
