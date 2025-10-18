
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class FileWorker {
    public static void main(String[] args) throws FileWorkerException {
        String FilePath = "";
        System.err.println("Writing file path");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        try {
            FilePath = reader.readLine();
            System.out.println("File Path: " + FilePath);
            System.out.println("File Worker is running...");
            System.out.println("ESC - stop the input");
        } catch (IOException e) {
            throw new FileWorkerException(e, 1);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FilePath))) {
            String text;

            while (!(text = reader.readLine()).equals("ESC")) {
                writer.write(text + "\n");
                writer.flush();
            }
            
        } catch (IOException e) {
            System.out.println(e.getMessage());
            System.exit(1);
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                throw new FileWorkerException(e, 1);
            }
        }

        
        System.out.println("File saved successfully!");

        try (
            BufferedWriter wrtext = new BufferedWriter(new OutputStreamWriter(System.out));
            BufferedReader rdtext = new BufferedReader(new FileReader(FilePath))
        ) {
            int c;
            while ((c = rdtext.read()) != -1) { 
                wrtext.write(c);
            }

        } catch (IOException e) {
            throw new FileWorkerException(e, 2);
        } 
    }
}

class FileWorkerException extends Exception{
    private final int number;
    public int getNumber() {return number;}
    public FileWorkerException(Exception exp, int number) {
        super(exp);
        this.number = number;
    }
}