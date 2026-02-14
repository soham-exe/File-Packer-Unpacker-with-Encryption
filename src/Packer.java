// Packer.java - Packs multiple files into one archive
import java.util.*;
import java.io.*;

public class Packer
{
    public static void main(String[] args) throws Exception
    {
        byte Key = 0x11; // XOR Key for encryption
        Scanner sobj = new Scanner(System.in);

        System.out.println("--------------------------------------------------");
        System.out.println("---------- Packer Unpacker ------------");
        System.out.println("--------------------------------------------------");
        
        System.out.println("Enter the name of folder containing files:");
        String FolderName = sobj.nextLine();
        FolderName = FolderName.replace("\"", "");                  // Remove quotes if user enters folder name with quotes

        System.out.println("Enter the name of packed file to create:");
        String PackName = sobj.nextLine();
        
        File fobj = new File(FolderName);

        if(fobj.exists() && fobj.isDirectory())
        {
            File PackObj = new File(PackName);
            PackObj.createNewFile();

            FileOutputStream foobj = new FileOutputStream(PackObj);
            File fArr[] = fobj.listFiles();

            System.out.println("Packing " + fArr.length + " files...");

            byte Buffer[] = new byte[1024];
            int iRet = 0;
            int counter = 0;

            for(File file : fArr)
            {
                // Only pack .txt files (Change this condition to pack other types)
                if(file.getName().endsWith(".txt"))     
                {   
                    // 1. Create Header (100 bytes)
                    // Format: "FileName FileSize       ..."
                    String Header = file.getName() + " " + file.length();
                    
                    // Padding with spaces to ensure header is exactly 100 bytes
                    while(Header.length() < 100)
                    {
                        Header = Header + " ";
                    }

                    // 2. Write Header
                    foobj.write(Header.getBytes(), 0, 100);

                    // 3. Write File Content (Encrypted)
                    FileInputStream fiobj = new FileInputStream(file);

                    while ((iRet = fiobj.read(Buffer)) != -1)
                    {
                        for(int j = 0; j < iRet; j++)
                        {
                            Buffer[j] = (byte)(Buffer[j] ^ Key); // Encryption
                        }
                        foobj.write(Buffer, 0, iRet);
                    }
                    
                    fiobj.close();
                    counter++;
                    System.out.println("Packed: " + file.getName());
                }
            }
            
            System.out.println("--------------------------------------------------");
            System.out.println("Successfully packed " + counter + " files.");
            System.out.println("--------------------------------------------------");
            
            foobj.close();
        }
        else
        {
            System.out.println("Error: Invalid folder name.");
        }
        sobj.close();
    }
}