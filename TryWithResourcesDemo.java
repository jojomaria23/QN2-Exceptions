import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesDemo {

    // Original leaky version (kept only as a comment for reference):
    //
    // BufferedReader br = new BufferedReader(new FileReader("data.txt"));
    // String line = br.readLine();
    // System.out.println(line);
    // br.close();   // never reached if readLine() throws -> handle leaks

    public static void main(String[] args) {
        // try-with-resources: BufferedReader implements Closeable, so it is
        // guaranteed to be closed automatically when the block exits,
        // whether normally or via an exception.
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("Could not read data.txt: " + e.getMessage());
        }
    }
}
