package Code;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Demo {

    public static void main(String[] args) {

    }

    public int Demo1(String s) {


        // 1. "hello world"
        // 2. "" and null
        // 3. 1234 !@#$^ UTF-8 unicode  KB
        // 4. 1GB string


        //List<String> res = new ArrayList<>();

        String[] res =  s.split(" ");

        System.out.println(Arrays.toString(res));

        return res.length;
    }
}
