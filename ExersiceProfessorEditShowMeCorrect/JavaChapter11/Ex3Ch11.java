/*
=======================================================================================
 * Write a program that replaces a line in a text file that consists of several lines.
=======================================================================================
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Ex3Ch11 {
    public static void main(String[] args) {
//==========================================================================================
        Scanner scanner = new Scanner(System.in);
        // Ask user for file name, line number, and new content
        System.out.print("Enter file name: ");
        String filePath = scanner.nextLine();
        System.out.print("Enter line number to replace: ");
        int lineToReplace = scanner.nextInt();
        scanner.nextLine(); // consume newline or clear buffer
        System.out.print("Enter new content for that line: ");
        String newLine = scanner.nextLine();

        try {
//==========================================================================================
            FileWriter write = new FileWriter("Data.txt");
            BufferedWriter buffer = new BufferedWriter(write);
//==========================================================================================
            buffer.write("LineOne This's my teacher.\n");
            buffer.write("LineTwo This's my teacher Java.\n");
            buffer.write("LineThree This's my teacher DSA.\n");
            buffer.write("LineFour This's my teacher DC.\n");
            buffer.write("LineFour This's my teacher DB.\n");
//==========================================================================================
            buffer.close(); // Always close to save properly
            write.close();
//==========================================================================================
            // Step 1: Count total lines 
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);
            int totalline = 0;
            while(br.readLine() != null){
                totalline++;
            }
            fr.close();
            br.close();
//==========================================================================================
            // Step 2: Read all lines into array
            String[] lines = new String[totalline];
            fr = new FileReader(filePath);
            br = new BufferedReader(fr);
            for(int i = 0; i < totalline; i++){
                lines[i] = br.readLine();
            }
            fr.close();
            br.close();
//==========================================================================================
            // Step 3: Replace the specified line
            if(lineToReplace > 0 && lineToReplace <= totalline){
                lines[lineToReplace - 1] = newLine;
            }else{
                System.out.println("Invalid line number.");
            }
//==========================================================================================
            // Step 4: Write all lines back to the file
           FileWriter fw = new FileWriter(filePath);
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i = 0; i < totalline; i++) {
                bw.write(lines[i]);
                bw.newLine();
            }
            bw.close();
            fw.close();
//==========================================================================================
            System.out.println("Line replaced successfully.");
//==========================================================================================
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
//==========================================================================================
    }
}
