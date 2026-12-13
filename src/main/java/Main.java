import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static int[] readFromFile(String filePath) throws FileNotFoundException {
        List<Integer> list = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextInt()) {
                list.add(scanner.nextInt());
            }
        }

        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }
    public static void main(String[] args){
        int[]numbers = new int[0];
        try{
             numbers = readFromFile("src/input.txt");
        }catch (FileNotFoundException e){
        }
        int[] counts = new int[1001];

        for (int n:numbers){
            counts[n]++;
        }

        int product = 1;
        for(int place = 1;place<=3;place++){
            int bestNum = -1;
            int bestCount = 100000000;
            for(int i = 0;i<counts.length;i++){
                if(counts[i]<bestCount && counts[i]!=0){
                    bestCount = counts[i];
                    bestNum= i;
                }
            }
            if(bestNum!=-1) {
                product *= bestNum;
                counts[bestNum]=0;
            }
        }
        System.out.println(product);
    }
}
//src/input.txt