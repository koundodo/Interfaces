import javax.swing.*;
import java.io.File;
import javax.swing.JFileChooser;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class ShortLister
{
    public static void main (String[] args)
    {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();
            Filter filter = new ShortWordFilter();

            try
            {
                Scanner fileScanner = new Scanner (selectedFile);

                System.out.println("Short words from file:");
                System.out.println("======================");

                while(fileScanner.hasNext())
                {
                   String word = fileScanner.next();

                   if(filter.accept(word))
                   {
                       System.out.println(word);
                   }

                }
                fileScanner.close();
            }
            catch(FileNotFoundException e)
            {
                System.out.println("File not found.");
            }

        }
        else
        {
            System.out.println("No file selected.");
        }

    }
}
