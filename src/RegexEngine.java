import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RegexEngine {
    public static void main(String[] args) throws Exception {
        boolean verbose = false;
        if(args.length > 0){
            verbose = "-v".equals(args[0]);
        }

        
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String regex = br.readLine();
        if (regex == null) {
            System.err.println("error: missing regex");
            System.exit(1);
        }
        
        if (verbose) {
            System.out.println("(transition table will go here)");
        }
        System.out.println("ready");

        String line;
        String regex1;
        while ((line = br.readLine()) != null) {

            System.out.println(false);
        }
    }
}