import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main3 {
    public static void main(String[]args) throws IOException {
        List<String> a = Files.readAllLines(Path.of("src/inpu3.txt"));
        int row = a.size();
        int cols = a.get(0).length();
        boolean[][] hasTree = new boolean[row][cols];
        List<int[]> trees = new ArrayList<>();
        System.out.println(a);
        for(int i = 0;i<row;i++) {
            for (int j = 0; j < cols; j++) {
                if (a.get(i).charAt(j)== '#') {
                    hasTree[i][j] = true;
                    trees.add(new int[]{i, j});
                }
            }
        }
        long count = 0;
        for(int i = 0;i<trees.size();i++){
            int r1 = trees.get(i)[0];
            int c1 = trees.get(i)[1];
            for(int j = 0;j<trees.size();j++){
                int r2 = trees.get(j)[0];
                int c2 = trees.get(j)[1];

                int dr = r2-r1;
                int dc = c2-c1;
                
                if(dr<0||dc<=0) continue;

                int r3 = r2 + dc;
                int c3 = c2 - dr;
                int r4 = r1 + dc;
                int c4 = c1 - dr;

                if (r3 >= 0 && r3 < row && c3 >= 0 && c3 < cols &&
                     r4 >= 0 && r4 < row && c4 >= 0 && c4 < cols) {
                     if (hasTree[r3][c3] && hasTree[r4][c4]) {
                         count++;
                         }
                     }
            }
        }
        System.out.println(count);
    }
}
