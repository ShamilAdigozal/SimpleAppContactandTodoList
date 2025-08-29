package HomeTask2;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InputMismatchException {
        File file = new File("contact.csv");
        if (!file.exists()) {
            file.createNewFile();
        }
        System.out.println("Elaqe kitabcasi");
        Scanner scanner=new Scanner(System.in);
        try {
            System.out.println("Zehmet olmasa ad daxil edin:");
            String name=scanner.nextLine();
            System.out.println("Zehmet olmasa nomreni daxil edin:");
            String number=scanner.nextLine();
            if(name.isEmpty() && number.isEmpty()){
                throw new InputMismatchException("Xeta bos input");
            }
            else{
                try(BufferedWriter writer=new BufferedWriter(new FileWriter(file,true))){
                      writer.write(name+","+number);
                      writer.newLine();

                }
                //  String line,sum="";
                try(BufferedReader bufferedReader=new BufferedReader(new FileReader(file))){
                    String line;
                    while ((line = bufferedReader.readLine()) != null) {
                        if (line.isBlank()) continue;
                        String[] parts = line.split(",", 2);
                        String ad = parts.length > 0 ? parts[0].trim() : "";
                        String no = parts.length > 1 ? parts[1].trim() : "";
                        System.out.println("Ad: " + ad + " Nomre: " + no + "\n");
                    }
                }


            }

        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }

    }
}
