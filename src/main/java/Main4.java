import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main4 {
    public static void main(String[] args) throws IOException {
        int count = 0;
        List<String> barcodes = Files.readAllLines(Path.of("src/input4.txt"));
        String s="";
        for(String barcode:barcodes){
            s+=barcode;
        }

            for(int l = 1;l<=s.length();l++){
                char[] pattern = new char[l];
                boolean ok = true;
                for(int i=0;i<s.length();i++){
                    if(s.charAt(i)=='?') continue;
                    int pos = i%l;
                    if(pattern[pos]=='\0') {
                         pattern[pos] = s.charAt(i);
                    }else if(pattern[pos]!=s.charAt(i)){
                        ok = false;
                        break;
                    }
                }
                if(ok){
                    count+=l;
                    break;
                }
            }


        System.out.println(count);
    }
}
