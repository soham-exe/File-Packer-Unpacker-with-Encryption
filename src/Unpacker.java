// Unpacker.java - Extracts files from the archive
import java.util.*;
import java.io.*;

public class Unpacker
{
    public static void main(String[] args) throws Exception 
    {
        byte Key = 0x11; // Must match the Packer key
        Scanner sobj = new Scanner(System.in);

        System.out.println("--------------------------------------------------");
        System.out.println("---------- Packer Unpacker ------------");
        System.out.println("--------------------------------------------------");

        System.out.println("Enter the name of Packed file:");
        String FileName = sobj.nextLine();
        FileName = FileName.replace("\"", ""); // Remove quotes if user enters file name with quotes
        
        File fpackobj = new File(FileName);

        if(!fpackobj.exists())
        {
            System.out.println("Error: Packed file not found.");
            sobj.close();
            return;
        }

        FileInputStream fiobj = new FileInputStream(fpackobj);
        byte bHeader[] = new byte[100]; // Fixed size header
        int fileCount = 0;

        // Loop through the packed file, reading 100-byte headers
        while(fiobj.read(bHeader, 0, 100) > 0)
        {
            // 1. Parse Header
            String Header = new String(bHeader);
            String Tokens[] = Header.trim().split(" ");

            String ExtractFileName = Tokens[0];
            int FileSize = Integer.parseInt(Tokens[1]);

            System.out.println("Unpacking: " + ExtractFileName + " (" + FileSize + " bytes)");

            // 2. Create Output File
            File fobj = new File(ExtractFileName);
            fobj.createNewFile();
            FileOutputStream foobj = new FileOutputStream(fobj);

            // 3. Read & Decrypt Data in Chunks (Memory Efficient)
            byte Buffer[] = new byte[1024];
            int bytesRead = 0;
            int totalBytesRead = 0;

            while(totalBytesRead < FileSize)
            {
                // Calculate how much to read (don't over-read into next file)
                int remaining = FileSize - totalBytesRead;
                int readSize = (remaining < Buffer.length) ? remaining : Buffer.length;

                bytesRead = fiobj.read(Buffer, 0, readSize);
                
                if(bytesRead == -1) break; // Should not happen if file is valid

                // Decrypt
                for(int i = 0; i < bytesRead; i++)
                {
                    Buffer[i] = (byte)(Buffer[i] ^ Key);
                }
                
                foobj.write(Buffer, 0, bytesRead);
                totalBytesRead += bytesRead;
            }

            foobj.close();
            fileCount++;
        }

        System.out.println("--------------------------------------------------");
        System.out.println("Successfully unpacked " + fileCount + " files.");
        System.out.println("--------------------------------------------------");

        fiobj.close();
        sobj.close();
    }
}