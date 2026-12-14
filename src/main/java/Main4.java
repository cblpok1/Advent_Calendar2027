import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main4 {
    public static void main(String[] args) throws IOException {
        int count = 0;
        List<String> barcodes = Files.readAllLines(Path.of("src/input4.txt"));
        for(String barcode:barcodes){
            for(int l = 1;l<=barcode.length();l++){
                char[] pattern = new char[l];
                boolean ok = true;
                for(int i=0;i<barcode.length();i++){
                    if(barcode.charAt(i)=='?') continue;
                    int pos = i%l;
                    if(pattern[pos]=='\0') {
                         pattern[pos] = barcode.charAt(i);
                    }else if(pattern[pos]!=barcode.charAt(i)){
                        ok = false;
                        break;
                    }
                }
                if(ok){
                    count+=l;
                    break;
                }
            }

        }
        System.out.println(count);
    }
}
