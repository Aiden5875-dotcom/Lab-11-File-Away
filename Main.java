import java.io.*;
import javax.swing.JFileChooser;
public class Main {
    public static void main(String[] args) throws IOException {
        JFileChooser chooser = new JFileChooser();
        int status = chooser.showOpenDialog(null);
        if (status == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            int lines = 0;
            int words = 0;
            int characters = 0;
            BufferedReader reader = new BufferedReader(new FileReader(selectedFile));
            String line;
            while ((line = reader.readLine()) != null) {
                lines++;
                characters += line.length();
                String[] wordArray = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    words += wordArray.length; }}

            reader.close();
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);
            System.out.println("File: " + selectedFile.getName()); }}}