import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main3 {
    public static void main(String[]args) throws IOException {
        List<String> a = Files.readAllLines(Path.of("src/inpu3.txt"));

        System.out.println(a);

        int row = a.size();
        int cols = a.get(0).length();
        int count = 0;
        for(int i = 0;i<cols;i++){
            for(int j = 0;j<row-1;j++){
                if(a.get(i).charAt(j)!='#') continue;
                int maxD = Math.min(row-i-1,cols-1-j);
                for(int z = 1;z<=maxD;z++){
                    if (a.get(i).charAt(j + z) == '#' &&
                            a.get(i + z).charAt(j) == '#' &&
                            a.get(i + z).charAt(j + z) == '#') {
                        count++;
                    }
                }
            }
        }
        System.out.println(count);
    }
}
