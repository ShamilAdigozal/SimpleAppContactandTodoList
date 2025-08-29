package HomeTask1;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InputMismatchException {

        File file = new File("tasks.txt");
        if (!file.exists()) {
            file.createNewFile();
        }

        System.out.println("To do list app e xosh gelmisiniz isteklerinizi yazin cixmaq ucun exit yazin terminala>>>");

        while (true) {
            Scanner scanner = new Scanner(System.in);

            //if(message.equalsIgnoreCase("exit")) return;
            try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true))) {
                bufferedWriter.write("------Butun Tapsiriqlar------\n");

                while (true) {
                    String message = scanner.nextLine();
                    if (message.equalsIgnoreCase("exit")) {


                        try (BufferedReader reader = new BufferedReader(new FileReader(file))){
                            String line;
                            while((line = reader.readLine()) != null){
                                System.out.println(line);
                            }
                        }
                        return;
                    } else if (message.isEmpty()) {
                        throw new InputMismatchException("Xeta bos input");

                    } else {
                        bufferedWriter.write(message + "\n");
                    }
                }
            }
            catch (InputMismatchException e){
                System.out.println(e.getMessage());
            }

        }



    }
}
